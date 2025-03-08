pipeline {
    agent any

    environment {
        IMAGE_NAME = "jneyralo/customer-service:1.1.0"
        DOCKERHUB_CREDENTIALS = "DOCKER_HUB_CREDENTIALS"
        BITBUCKET_CREDENTIALS = "BITBUCKET_CREDENTIALS"
    }

    stages {
        stage('Build') {
            steps {
                script {
                    echo "Clonando el código desde Bitbucket..."
                }
                deleteDir()
                git branch: 'study/GAGE_D001_entrega_continua',
                        credentialsId: BITBUCKET_CREDENTIALS,
                        url: 'https://bitbucket.org/luegmy/customer-service.git'

                script {
                    echo "Compilando la aplicación y generando el .jar..."
                }
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Deploy') {
            steps {
                script {
                    echo "Construyendo la imagen Docker..."
                }
                sh 'docker build -t $IMAGE_NAME .'

                script {
                    echo "Deteniendo instancia anterior (si existe)..."
                }
                sh 'docker-compose down || true'

                script {
                    echo "Levantando servicio en entorno de pruebas..."
                }
                sh 'docker-compose up -d --force-recreate'
            }
        }

        stage('Test') {
            steps {
                script {
                    echo "Ejecutando pruebas sobre el servicio desplegado..."
                }
                sh 'mvn test'
                sh 'mvn jacoco:report'
            }
        }

        stage('Release') {
            steps {
                script {
                    echo "Subiendo la imagen a Docker Hub..."
                }
                withDockerRegistry([credentialsId: DOCKERHUB_CREDENTIALS, url: '']) {
                    sh "docker push $IMAGE_NAME"
                }
            }
        }
    }

    post {
        success {
            echo '¡Despliegue exitoso!'
        }

        failure {
            echo '¡Despliegue fallido!'
        }
    }
}

