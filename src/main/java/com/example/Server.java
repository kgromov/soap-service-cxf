package com.example;


import com.example.personservice.PersonServiceImpl;

import javax.xml.ws.Endpoint;

public class Server {
    public static void main(String[] args) {
        Endpoint.publish(
                "http://localhost:8080/ws/PersonService",
                new PersonServiceImpl()
        );
    }
}
