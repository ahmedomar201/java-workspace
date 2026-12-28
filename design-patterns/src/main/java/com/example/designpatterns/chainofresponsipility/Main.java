package com.example.designpatterns.chainofresponsipility;

public class Main {
    public static void main(String[] args) {

        final Handler forthHandler = new ForthHandler(null);
        final Handler thirdHandler = new ThirdHandler(forthHandler);
        final Handler secondHandler = new SecondHandler(thirdHandler);
        final Handler firstHandler = new FirstHandler(secondHandler);

        try {
            firstHandler.handler("forth");
        } catch (ChainOfResponsibilityException e) {
            System.out.println(e.getMessage());
        }

    }
}