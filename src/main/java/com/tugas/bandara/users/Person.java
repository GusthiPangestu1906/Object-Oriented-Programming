package com.tugas.bandara.users;

public abstract class Person {
    
    protected String id;
    protected String namaLengkap;
    protected String noTelp;

    public Person(String id, String namaLengkap, String noTelp) {
        this.id = id;
        this.namaLengkap = namaLengkap;
        this.noTelp = noTelp;
    }
    
    public String getId() {
        return this.id;
    }

    public abstract String getInfo(); 
}