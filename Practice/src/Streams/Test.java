package Streams;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {
        String[] examples = {
                "com.example.project.ClassOne.java",
                "org.sample.module.ClassTwo.java",
                "net.test.application.ClassThree.java",
                "io.demo.package.ClassFour.java",
                "edu.university.department.ClassFive.java",
                "tech.company.product.ClassSix.java"
        };

        printClasses(examples);
    }

    public static void printClasses(String[] examples) {

        String lastOutput = "";

        for (String fullName : examples) {

            String output = fullName.substring(fullName.lastIndexOf('/') + 1);

            output = output.replace(".java", "");

            String finalOutput = output.substring(output.lastIndexOf('.') + 1);

            lastOutput = lastOutput + "," + finalOutput;

//            System.out.println(finalOutput);
        }

        System.out.println(lastOutput);
    }

}
