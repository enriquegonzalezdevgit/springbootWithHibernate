package com.juniorgonzalez.spring;

import com.juniorgonzalez.spring.dao.CourseDao;
import com.juniorgonzalez.spring.dao.SocialMediaDao;
import com.juniorgonzalez.spring.dao.TeacherDao;
import com.juniorgonzalez.spring.model.Course;
import com.juniorgonzalez.spring.model.SocialMedia;
import com.juniorgonzalez.spring.model.Teacher;
import com.juniorgonzalez.spring.model.TeacherSocialMedia;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SpringbootWithHibernateApplicationTests {

    @Autowired
    private TeacherDao teacherDao;
    @Autowired
    private CourseDao courseDao;
    @Autowired
    private SocialMediaDao socialMediaDao;

    @Test
    void gestionaCursosPorProfesor() {
        Teacher teacher = new Teacher("Ana", "ana.png", null, null);
        teacherDao.saveTeacher(teacher);
        courseDao.saveCourse(new Course("Java", "Spring", "API", teacher));

        assertEquals(1, courseDao.findByIdTeacher(teacher.getIdTeacher()).size());
        Course course = courseDao.findByName("Java");
        course.setThemes("Hibernate");
        courseDao.updateCourse(course);
        assertEquals("Hibernate", courseDao.findById(course.getIdCourse()).getThemes());
        courseDao.deleteCourseById(course.getIdCourse());
        assertTrue(courseDao.findAllCourses().isEmpty());
    }

    @Test
    void buscaRedSocialPorApodo() {
        SocialMedia github = new SocialMedia("GitHub", "github.png", null);
        socialMediaDao.saveSocialMedia(github);
        teacherDao.saveTeacher(new Teacher("Luis", "luis.png", null,
                Set.of(new TeacherSocialMedia("luisdev", null, github))));

        assertEquals("GitHub", socialMediaDao.findByName("GitHub").getName());
        assertNotNull(socialMediaDao.findSocialMediaByIdAndName(github.getIdSocialMedia(), "luisdev"));
        assertNull(socialMediaDao.findSocialMediaByIdAndName(github.getIdSocialMedia(), "otro"));
    }
}
