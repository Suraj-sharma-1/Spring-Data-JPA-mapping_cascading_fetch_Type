package com.codingshuttle.hospitalManagement.dto;

import com.codingshuttle.hospitalManagement.entity.type.BloodGroupType;
import lombok.Data;

@Data
public class BloodGroupStats {

    private final BloodGroupType bloodGroupType;
    private  final Long count;


}
