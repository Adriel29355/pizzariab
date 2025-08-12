package com.itb.inf2bm.pizzariab.model.entity;

  public class Telefone {
    private long id;
    private char ddd;
    private String numero;
    private boolean codStatus;

      public long getId() {
          return id;
      }

      public void setId(long id) {
          this.id = id;
      }

      public char getDdd() {
          return ddd;
      }

      public void setDdd(char ddd) {
          this.ddd = ddd;
      }

      public String getNumero() {
          return numero;
      }

      public void setNumero(String numero) {
          this.numero = numero;
      }

      public boolean isCodStatus() {
          return codStatus;
      }

      public void setCodStatus(boolean codStatus) {
          this.codStatus = codStatus;
      }
  }
