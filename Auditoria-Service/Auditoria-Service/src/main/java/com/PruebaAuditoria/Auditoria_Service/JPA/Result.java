package com.PruebaAuditoria.Auditoria_Service.JPA;

import java.util.List;

public class Result<T> {

    public boolean correct;
    public String errorMessage;
    public Object object;
    public List<Object> objects;
    public Exception ex;
    public int Status;
}