package se.iths.joakim.jdbc;

import se.iths.joakim.jdbc.dao.PersonDAOImpl;
import se.iths.joakim.jdbc.model.Person;
import se.iths.joakim.jdbc.service.PersonService;

import java.util.List;

public class MainRefactored {

    public static void main(String[] args) {

        PersonDAOImpl dao = new PersonDAOImpl();
        PersonService service = new PersonService(dao);


        // findAll();
        List<Person> persons = dao.findAll();
        for (Person person : persons) {
            System.out.println(person);
        }


        // findById();
        Person personFindById = dao.findById(7);
        System.out.println(personFindById);


        // insert();
        Person personInsert = new Person("Jan", "Jansson",
                java.sql.Date.valueOf("1982-09-21"), 57000);
        dao.insert(personInsert);


        // update();
        Person personUpdate = dao.findById(2);
        personUpdate.setFirstName("Henrik");
        dao.update(personUpdate);


        // delete();
        dao.delete(12);


        Person p = new Person();
        p.setFirstName("Rut");
        p.setLastName("Lundblad");
        p.setDob(java.sql.Date.valueOf("1965-10-01"));
        p.setIncome(45000);

        service.addPerson(p);

        List<Person> rich = service.getPersonsWithIncomeAbove(43000);
        System.out.println("Personer med hög inkomst: " + rich.size());
    }
}
