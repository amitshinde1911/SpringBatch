package com.spring.springbatch.config;

import com.spring.springbatch.Entity.Person;
import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.batch.item.file.transform.FieldSet;

public class PersonFieldSetMapper implements FieldSetMapper<Person> {
    @Override
    public Person mapFieldSet(FieldSet fieldSet) {
        Person person = new Person();
        person.setFirstName(fieldSet.readString("firstName"));
        person.setLastName(fieldSet.readString("lastName"));
        person.setGender(fieldSet.readString("gender"));
        person.setEmail(fieldSet.readString("email"));
        person.setPhone(fieldSet.readString("phone"));
        person.setDateOfBirth(fieldSet.readString("dateOfBirth"));
        person.setJobTitle(fieldSet.readString("jobTitle"));
        return person;
    }
}
