package com.edu.config;

import com.edu.model.*;
import com.edu.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final AssignmentRepository assignmentRepository;
    private final SubmissionRepository submissionRepository;
    private final GradeRepository gradeRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           CourseRepository courseRepository,
                           EnrollmentRepository enrollmentRepository,
                           AssignmentRepository assignmentRepository,
                           SubmissionRepository submissionRepository,
                           GradeRepository gradeRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.assignmentRepository = assignmentRepository;
        this.submissionRepository = submissionRepository;
        this.gradeRepository = gradeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return;
        }

        User t1 = userRepository.save(new User("zhangwei", passwordEncoder.encode("123456"), "TEACHER", "张伟", "zhangwei@edu.com"));
        User t2 = userRepository.save(new User("lina", passwordEncoder.encode("123456"), "TEACHER", "李娜", "lina@edu.com"));
        User t3 = userRepository.save(new User("wangfang", passwordEncoder.encode("123456"), "TEACHER", "王芳", "wangfang@edu.com"));

        User s1 = userRepository.save(new User("liuming", passwordEncoder.encode("123456"), "STUDENT", "刘明", "liuming@edu.com"));
        User s2 = userRepository.save(new User("chenxiao", passwordEncoder.encode("123456"), "STUDENT", "陈晓", "chenxiao@edu.com"));
        User s3 = userRepository.save(new User("zhaoyang", passwordEncoder.encode("123456"), "STUDENT", "赵阳", "zhaoyang@edu.com"));
        User s4 = userRepository.save(new User("sunli", passwordEncoder.encode("123456"), "STUDENT", "孙丽", "sunli@edu.com"));
        User s5 = userRepository.save(new User("zhoujie", passwordEncoder.encode("123456"), "STUDENT", "周杰", "zhoujie@edu.com"));
        User s6 = userRepository.save(new User("wumin", passwordEncoder.encode("123456"), "STUDENT", "吴敏", "wumin@edu.com"));
        User s7 = userRepository.save(new User("zhenghua", passwordEncoder.encode("123456"), "STUDENT", "郑华", "zhenghua@edu.com"));
        User s8 = userRepository.save(new User("huangxin", passwordEncoder.encode("123456"), "STUDENT", "黄鑫", "huangxin@edu.com"));
        User s9 = userRepository.save(new User("linyu", passwordEncoder.encode("123456"), "STUDENT", "林宇", "linyu@edu.com"));
        User s10 = userRepository.save(new User("xujia", passwordEncoder.encode("123456"), "STUDENT", "许佳", "xujia@edu.com"));

        Course c1 = courseRepository.save(new Course("Java程序设计", "Java语言基础与面向对象编程", "编程", t1.getId(), t1.getName(), 40));
        Course c2 = courseRepository.save(new Course("数据结构与算法", "常见数据结构及经典算法分析", "计算机科学", t1.getId(), t1.getName(), 35));
        Course c3 = courseRepository.save(new Course("数据库原理", "关系型数据库设计与SQL优化", "计算机科学", t2.getId(), t2.getName(), 30));
        Course c4 = courseRepository.save(new Course("Web前端开发", "HTML/CSS/JavaScript及前端框架", "编程", t2.getId(), t2.getName(), 45));
        Course c5 = courseRepository.save(new Course("人工智能导论", "机器学习与深度学习基础", "人工智能", t3.getId(), t3.getName(), 25));

        enrollmentRepository.save(new Enrollment(s1.getId(), s1.getName(), c1.getId(), c1.getTitle()));
        enrollmentRepository.save(new Enrollment(s2.getId(), s2.getName(), c1.getId(), c1.getTitle()));
        enrollmentRepository.save(new Enrollment(s3.getId(), s3.getName(), c1.getId(), c1.getTitle()));
        enrollmentRepository.save(new Enrollment(s4.getId(), s4.getName(), c1.getId(), c1.getTitle()));
        enrollmentRepository.save(new Enrollment(s5.getId(), s5.getName(), c1.getId(), c1.getTitle()));
        enrollmentRepository.save(new Enrollment(s1.getId(), s1.getName(), c2.getId(), c2.getTitle()));
        enrollmentRepository.save(new Enrollment(s2.getId(), s2.getName(), c2.getId(), c2.getTitle()));
        enrollmentRepository.save(new Enrollment(s6.getId(), s6.getName(), c2.getId(), c2.getTitle()));
        enrollmentRepository.save(new Enrollment(s7.getId(), s7.getName(), c3.getId(), c3.getTitle()));
        enrollmentRepository.save(new Enrollment(s8.getId(), s8.getName(), c3.getId(), c3.getTitle()));
        enrollmentRepository.save(new Enrollment(s9.getId(), s9.getName(), c4.getId(), c4.getTitle()));
        enrollmentRepository.save(new Enrollment(s10.getId(), s10.getName(), c4.getId(), c4.getTitle()));
        enrollmentRepository.save(new Enrollment(s3.getId(), s3.getName(), c5.getId(), c5.getTitle()));
        enrollmentRepository.save(new Enrollment(s6.getId(), s6.getName(), c5.getId(), c5.getTitle()));

        Assignment a1 = assignmentRepository.save(new Assignment("Java面向对象实验", "编写一个学生管理系统的类结构", c1.getId(), c1.getTitle(), 100, LocalDateTime.now().plusDays(7)));
        Assignment a2 = assignmentRepository.save(new Assignment("Java集合框架练习", "使用List和Map实现通讯录", c1.getId(), c1.getTitle(), 100, LocalDateTime.now().plusDays(14)));
        Assignment a3 = assignmentRepository.save(new Assignment("排序算法实现", "实现快排、归并排序并分析复杂度", c2.getId(), c2.getTitle(), 100, LocalDateTime.now().plusDays(10)));
        Assignment a4 = assignmentRepository.save(new Assignment("二叉树遍历", "实现前序、中序、后序及层序遍历", c2.getId(), c2.getTitle(), 100, LocalDateTime.now().plusDays(12)));
        Assignment a5 = assignmentRepository.save(new Assignment("SQL查询优化", "针对给定场景编写优化SQL", c3.getId(), c3.getTitle(), 100, LocalDateTime.now().plusDays(7)));
        Assignment a6 = assignmentRepository.save(new Assignment("数据库设计项目", "设计一个电商系统的数据库", c3.getId(), c3.getTitle(), 100, LocalDateTime.now().plusDays(21)));
        Assignment a7 = assignmentRepository.save(new Assignment("响应式网页设计", "使用CSS Grid和Flexbox实现响应式布局", c4.getId(), c4.getTitle(), 100, LocalDateTime.now().plusDays(10)));
        Assignment a8 = assignmentRepository.save(new Assignment("神经网络基础实验", "使用Python实现简单的BP神经网络", c5.getId(), c5.getTitle(), 100, LocalDateTime.now().plusDays(14)));

        Submission sub1 = submissionRepository.save(new Submission(a1.getId(), a1.getTitle(), s1.getId(), s1.getName(), "已完成学生管理系统的类结构设计，包含Student、Course、Grade三个核心类，使用继承和接口实现了多态。"));
        Submission sub2 = submissionRepository.save(new Submission(a1.getId(), a1.getTitle(), s2.getId(), s2.getName(), "实现了基本的学生类和课程类，使用了封装和继承，但接口部分还未完善。"));
        Submission sub3 = submissionRepository.save(new Submission(a3.getId(), a3.getTitle(), s1.getId(), s1.getName(), "实现了快速排序和归并排序，时间复杂度分析：快排平均O(nlogn)，归并稳定O(nlogn)。"));
        Submission sub4 = submissionRepository.save(new Submission(a5.getId(), a5.getTitle(), s7.getId(), s7.getName(), "针对查询场景编写了优化SQL，添加了索引建议，查询时间从2s降低到50ms。"));
        Submission sub5 = submissionRepository.save(new Submission(a7.getId(), a7.getTitle(), s9.getId(), s9.getName(), "使用CSS Grid实现了主布局，Flexbox实现了导航栏和卡片组件，支持移动端适配。"));

        gradeRepository.save(new Grade(sub1.getId(), a1.getId(), s1.getId(), s1.getName(), 92, "类结构设计合理，多态运用得当，建议增加异常处理", t1.getId(), t1.getName()));
        gradeRepository.save(new Grade(sub2.getId(), a1.getId(), s2.getId(), s2.getName(), 78, "基本功能完成，接口部分需要补充", t1.getId(), t1.getName()));
        gradeRepository.save(new Grade(sub3.getId(), a3.getId(), s1.getId(), s1.getName(), 88, "排序实现正确，复杂度分析准确，建议补充边界条件测试", t1.getId(), t1.getName()));
        gradeRepository.save(new Grade(sub4.getId(), a5.getId(), s7.getId(), s7.getName(), 85, "SQL优化有效，索引建议合理，注意索引维护成本", t2.getId(), t2.getName()));
    }
}
