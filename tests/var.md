### **Question 1 – Basic usage**

What is the output of the following code?

```
public class Main {
    public static void main(String[] args) {
        var number = 10;
        System.out.println(number);
    }
}
```

- A. Compilation error
- B. `10`
- C. `10.0`
- D. `null`

### **Question 2 – Type inference**

What is the inferred type of `name`?

```
var name = "Java 21";
```

- A. Object
- B. char
- C. String
- D. var

### **Question 3 – Initialization**

Does the following code compile?

```
public class Main {
    public static void main(String[] args) {
        var age;
        age = 25;
        System.out.println(age);
    }
}
```

- A. Yes, output is 25
- B. Yes, output is null
- C. No, because `var` requires an initializer
- D. No, because `var` cannot store integers

### **Question 4 – Changing the value**

What happens when this code is executed?

```
public class Main {
    public static void main(String[] args) {
        var number = 10;
        number = 20;
        number = "Java";
        System.out.println(number);
    }
}
```

- A. Prints `Java`
- B. Prints `20`
- C. Compilation error
- D. Runtime exception

### **Question 5 – Using&#x20;**`var`**&#x20;with loops**

What is the output?

```
public class Main {
    public static void main(String[] args) {
        var numbers = new int[]{1, 2, 3};

        for (var n : numbers) {
            System.out.print(n + " ");
        }
    }
}
```

- A. `1 2 3`
- B. Compilation error
- C. `123`
- D. `null`

### **Question 6 – Invalid declarations**

Which declaration is NOT valid in Java 21?

- A. `var x = 100;`
- B. `var text = "Hello";`
- C. `var list = new java.util.ArrayList<String>();`
- D. `var x = null;`
