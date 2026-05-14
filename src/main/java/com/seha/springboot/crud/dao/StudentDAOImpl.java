package com.seha.springboot.crud.dao;

import com.seha.springboot.crud.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class StudentDAOImpl implements StudentDAO{

    //field for entity manager
    private EntityManager entityManager;


    //inject entity manager using StudentDAOImpl constructor
    @Autowired
    public StudentDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    @Transactional
    public void save(Student student) {
        entityManager.persist(student);
    }

    @Override
    public Student findById(Integer id) {
        return entityManager.find(Student.class, id);

        /*
        Student student = entityManager.find(Student.class, id);
        return student;
        */
    }


    @Override
    public List<Student> findAll() {

        //create a query
        TypedQuery<Student> query1 = entityManager.createQuery("From Student", Student.class);

        //TypedQuery<Student> query1 = entityManager.createQuery("From Student order by lastName", Student.class);
        //TypedQuery<Student> query1 = entityManager.createQuery("From Student order by lastName asc ", Student.class);
        //TypedQuery<Student> query1 = entityManager.createQuery("From Student order by lastName desc ", Student.class);


        //return query result
        return query1.getResultList();
    }


    @Override
    public List<Student> findByLastName(String lastName) {

        //create a query
        TypedQuery<Student> query1 = entityManager.createQuery(
                "FROM Student WHERE lastName=:dataAsParam1",
                Student.class
        );

        //set query parameter
        query1.setParameter("dataAsParam1", lastName);

        //return query result
        return query1.getResultList();
    }

    @Transactional
    @Override
    public void update(Student student) {
        entityManager.merge(student);
    }

    @Transactional
    @Override
    public void delete(Integer id) {
        //retrieve the student obj
        Student student1 = entityManager.find(Student.class, id);

        //delete the student from the student table
        entityManager.remove(student1);

    }


    @Override
    @Transactional
    public int deleteAll() {
        return entityManager.createQuery("DELETE FROM Student").executeUpdate();

    /*
        int deletedRows1 = entityManager.createQuery("DELETE FROM Student").executeUpdate();
        return deletedRows1;
    */
    }
}

