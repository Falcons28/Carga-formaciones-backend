package com.dn.formaciones.exception;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ExceptionDto {
  private String hora;
  private String mensaje;
  private String url;
  private int codeStatus;
}
