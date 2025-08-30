package com.phoenix.spring_jdbc_demo.repository;

import com.phoenix.spring_jdbc_demo.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    private JdbcTemplate template;

    public JdbcTemplate getTemplate() {
        return template;
    }

    @Autowired
    public void setTemplate(JdbcTemplate template) {
        this.template = template;
    }

    public void createStudent(Student student){
        String sql = "insert into student (id, name, department) values (?, ?, ?)";
        int rows = template.update(sql, student.getId(), student.getName(), student.getDepartment());
        System.out.println(rows +" row(s) affected.");
    }

    public List<Student> getStudents(){
        String sql = "select * from student";
        RowMapper<Student> rowMapper = (ResultSet rs, int rowNum) -> {
                Student std = new Student();
                std.setId(rs.getInt(1));
                std.setName(rs.getString(2));
                std.setDepartment(rs.getString(3));
                return std ;
        };
        return template.query(sql, rowMapper);
    }
}
