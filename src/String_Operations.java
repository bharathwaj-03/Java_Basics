import java.util.*;

public class String_Operations {

    public static void main(String[] args) {
//
//        Questions
//        1. Remove leading and trailing spaces from the employee name.
        String name=" Bharathwaj    ";
        System.out.println(name.trim());
//        2. Convert the employee email address to lowercase.
        String email="BHARATH@gmail.com";
        System.out.println(email.toLowerCase());
//        3. Validate whether the email address is in a valid format.

        boolean isValidEmail =
                email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
        System.out.println("isValidEmail: "+isValidEmail);

//        4. Validate that the Employee ID follows the format EMP-1234.
        String employeeId="EMP-1233";
        boolean validEmpId = employeeId.matches("EMP-\\d{4}");
        System.out.println(validEmpId);
//        5. Generate a username using the employee's first and last name.
        String empName="Bharathwaj Vijay";

        String[] parts = empName.split("\\s+");
        String username = parts[0].toLowerCase() + "." +
                parts[parts.length - 1].toLowerCase();
        System.out.println(username);

//        6. Count the number of words in the employee name.
        int wordCount = empName.split("\\s+").length;
        System.out.println(wordCount);
//        7. Determine whether the password is strong based on standard rules.
        String password="12343@@$$%fjenfmnDD";

        boolean strongPassword = password.matches(
                "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$"
        );
        System.out.println(strongPassword);


//        8. Mask the email address before displaying it.

        String[] e = email.split("@");
        String masked = e[0].charAt(0) + "*****@" + e[1];
        System.out.println(masked);
//        9. Identify duplicate email addresses from a list of employees.

        List<String> emailList= new ArrayList<>();
        emailList.add("bharath@gmail.com");
        emailList.add("sid@gmail.com");
        emailList.add("alan@gmail.com");
        emailList.add("sid@gmail.com");

        Set<String> seen = new HashSet<>();
        Set<String> duplicates = new HashSet<>();

        for (String str : emailList) {
            if (!seen.add(str)) duplicates.add(str);
        }
        System.out.println(seen);
        System.out.println(duplicates);

//        10. Extract the domain name from the email address.
        String domain = email.substring(email.indexOf("@") + 1);
        System.out.println(domain);
//        11. Count the number of vowels in the employee name.
        List<Character> vowels= new ArrayList<>();
        vowels.add('a');
        vowels.add('e');
        vowels.add('i');
        vowels.add('o');
        vowels.add('u');
        int count=0;
        for(int i=0;i<empName.length();i++){
            if(vowels.contains(empName.charAt(i))){
                count++;
            }
        }
        System.out.println("vowels count: "+count);
//        12. Count the number of uppercase, lowercase, digits, and special characters in the password.

        int upper=0, lower=0, digit=0, special=0;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) upper++;
            else if (Character.isLowerCase(c)) lower++;
            else if (Character.isDigit(c)) digit++;
            else special++;
        }
System.out.println("upper: "+upper+" lower: "+lower+" digit: "+digit+" special: "+special);
//        13. Reverse the employee name.

        StringBuilder reverse= new StringBuilder(empName).reverse();
        System.out.println(reverse);
//        14. Check whether the employee name is a palindrome after removing spaces and ignoring case.
        String trimmedName=empName.replaceAll("\\s+","").toLowerCase();
        String reverseName= new StringBuilder(trimmedName).reverse().toString();
        System.out.println(trimmedName);
        System.out.println(reverseName);
        if(trimmedName.equals(reverseName)){
            System.out.println("Its a palindrome");
        } else{
            System.out.println("Its not a palindrome");
        }
//        15. Find the first non-repeated character in the employee name.

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char c : trimmedName.toCharArray())
            map.put(c, map.getOrDefault(c, 0) + 1);

        String firstUnique = "";
        for (var v : map.entrySet()) {
            if (v.getValue() == 1) {
                firstUnique+=v.getKey();
                break;
            }
        }
        System.out.println(firstUnique);

//        16. Find the most frequently occurring character in the employee name.

        char mostFreq='\0';
        int max = 0;
        System.out.println(map);

        for (var v1 : map.entrySet()) {
            if (v1.getValue() > max) {
                max = v1.getValue();
                mostFreq=v1.getKey();

            }
        }
        System.out.println(mostFreq);

//        17. Replace all spaces in the employee name with underscores.
        String updatedName = empName.replace(" ", "_");
        System.out.println(updatedName);
//        18. Compare two employee names using both == and equals(). Explain the difference.

        String a = "Virat";
        String b = new String("Virat");

     //   a == b        // false → compares the hashcode memory space
     //   a.equals(b)  // true  → compares actual string  content

//        19. Sort a list of employee names alphabetically.
        List<String > employees= new ArrayList<>();
        employees.add("Hari");
        employees.add("Alan");
        employees.add("Bharath");
        employees.add("Prajwal");
        Collections.sort(employees);

        System.out.println(employees);
//        20. Generate an employee code using the employee's initials and numeric part of the Employee ID

        String initials = "" + parts[0].charAt(0)
                + parts[parts.length - 1].charAt(0);
        String number = employeeId.split("-")[1];

        String empCode = initials.toUpperCase() + number;
        System.out.println(empCode);


    }
}
