package com.gage.customer.service.dto;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@SuppressFBWarnings
public class CustomerDTO {
    private String numberId;
    private String firstName;
    private String lastName;
    private String email;
    private String photoUrl;
    private String state;
    private RegionDTO region;
}
