package ru.kuznetsova.SpringProject.task16;

import org.springframework.beans.factory.FactoryBean;

public class CustomFactoryBean implements FactoryBean<MyServiceTask16> {

    @Override
    public MyServiceTask16 getObject() throws Exception {
        return new MyServiceTask16();
    }

    @Override
    public Class<?> getObjectType() {
        return MyServiceTask16.class;
    }
}
