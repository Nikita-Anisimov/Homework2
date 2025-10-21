//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1:");
        var dog = 8.0;
            System.out.println(dog);

        var cat = 3.6;
            System.out.println(cat);

        var paper = 763789;
            System.out.println(paper);

        System.out.println("Задача 2:");
        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        System.out.println("Задача 3:");
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        System.out.println("Задача 4:");
        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);

        System.out.println("Задача 5:");
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog /3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);

        System.out.println("Задача 6-7:");
        var boxerWeight1 = 78.2;
        var boxerWeight2 = 82.7;
        var totalWeight = boxerWeight1 + boxerWeight2;
        System.out.println("Суммарный вес боксеров = " + totalWeight + "кг");
        var weightDifference = boxerWeight1 - boxerWeight2;
        System.out.println("Разница в весе = " + weightDifference + "кг");
        var weightDifference2 = boxerWeight2 % boxerWeight1;
        System.out.println("Разница в весе (2) = " + weightDifference2 + "кг");

        System.out.println("Задача 8:");
        var totalTime = 640;
        var employeeTime = 8;
        var totalEmployees = totalTime / employeeTime;
        System.out.println("Всего работников в компании = " + totalEmployees + "человек");
        totalEmployees = totalEmployees + 94;
        var employeeTime2 = totalTime / totalEmployees;
        System.out.println("Если в компании работает = " + totalEmployees + " человек, то всего " + employeeTime2 + " часа работы может быть поделено между сотрудниками");

    }
}