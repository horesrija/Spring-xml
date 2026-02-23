package com.example;
import org.springframework.jdbc.core.JdbcTemplate;
public class Jdbc {
    private JdbcTemplate jt;

    public void setJt(JdbcTemplate jt) {
        this.jt = jt;
    }

    public Jdbc(){

    }
    public Jdbc(JdbcTemplate jt){
        this.jt=jt;
    }
    void createTable()
    {
        jt.execute("create table demospring(id number,name varchar2(22)");
        IO.println("table created");

    }
}
