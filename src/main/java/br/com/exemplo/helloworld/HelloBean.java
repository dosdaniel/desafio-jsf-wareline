package br.com.exemplo.helloworld;

import javax.enterprise.context.RequestScoped;
import javax.inject.Named;

@Named
@RequestScoped
public class HelloBean {
    public String getMensagem() {
        return "Hello World de um bean JSF (Java 8)!";
    }
}
