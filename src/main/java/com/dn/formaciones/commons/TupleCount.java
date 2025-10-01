package com.dn.formaciones.commons;

import jakarta.persistence.Tuple;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class TupleCount {

    private List<Tuple> tuple;
    private Long count;

}
