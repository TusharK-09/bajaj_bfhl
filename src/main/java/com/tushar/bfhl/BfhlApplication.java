package com.tushar.bfhl;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@SpringBootApplication
public class BfhlApplication {
    public static void main(String[] args) {
        SpringApplication.run(BfhlApplication.class, args);
    }
}

class Config {
    static final String FULL_NAME   = "Tushar_Koundal";
    static final String DOB         = "09112005";
    static final String EMAIL       = "tushar1071.be23@chitkara.edu.in";
    static final String ROLL_NUMBER = "2310991071";
    static final String USER_ID     = FULL_NAME + "_" + DOB;
}

class BfhlRequest {
    @JsonProperty("data")
    private List<String> data;

    public List<String> getData() { return data; }
    public void setData(List<String> data) { this.data = data; }
}

class BfhlResponse {
    @JsonProperty("is_success")       private boolean isSuccess;
    @JsonProperty("user_id")          private String userId;
    @JsonProperty("email")            private String email;
    @JsonProperty("roll_number")      private String rollNumber;
    @JsonProperty("odd_numbers")      private List<String> oddNumbers;
    @JsonProperty("even_numbers")     private List<String> evenNumbers;
    @JsonProperty("alphabets")        private List<String> alphabets;
    @JsonProperty("special_characters") private List<String> specialCharacters;
    @JsonProperty("sum")              private String sum;
    @JsonProperty("concat_string")    private String concatString;

    
    public boolean isSuccess()                     { return isSuccess; }
    public String getUserId()                      { return userId; }
    public String getEmail()                       { return email; }
    public String getRollNumber()                  { return rollNumber; }
    public List<String> getOddNumbers()            { return oddNumbers; }
    public List<String> getEvenNumbers()           { return evenNumbers; }
    public List<String> getAlphabets()             { return alphabets; }
    public List<String> getSpecialCharacters()     { return specialCharacters; }
    public String getSum()                         { return sum; }
    public String getConcatString()                { return concatString; }

    // Setters
    public void setSuccess(boolean v)              { this.isSuccess = v; }
    public void setUserId(String v)                { this.userId = v; }
    public void setEmail(String v)                 { this.email = v; }
    public void setRollNumber(String v)            { this.rollNumber = v; }
    public void setOddNumbers(List<String> v)      { this.oddNumbers = v; }
    public void setEvenNumbers(List<String> v)     { this.evenNumbers = v; }
    public void setAlphabets(List<String> v)       { this.alphabets = v; }
    public void setSpecialCharacters(List<String> v){ this.specialCharacters = v; }
    public void setSum(String v)                   { this.sum = v; }
    public void setConcatString(String v)          { this.concatString = v; }
}

// ─── CONTROLLER ────────────────────────────────────────────
@RestController
@RequestMapping("/bfhl")
class BfhlController {

    @PostMapping
    public ResponseEntity<?> process(@RequestBody BfhlRequest req) {
        if (req.getData() == null) {
            return ResponseEntity.badRequest()
                .body("{\"is_success\":false,\"error\":\"data field is required\"}");
        }

        List<String> data         = req.getData();
        List<String> oddNumbers   = new ArrayList<>();
        List<String> evenNumbers  = new ArrayList<>();
        List<String> alphabets    = new ArrayList<>();
        List<String> specialChars = new ArrayList<>();
        List<Character> alphaChars = new ArrayList<>();
        long sum = 0;

        for (String item : data) {
            if (isNumber(item)) {
                long val = Long.parseLong(item);
                if (val % 2 == 0) evenNumbers.add(item);
                else               oddNumbers.add(item);
                sum += val;
            } else if (isAlpha(item)) {
                alphabets.add(item.toUpperCase());
                for (char c : item.toCharArray()) alphaChars.add(c);
            } else if (isSpecial(item)) {
                specialChars.add(item);
            }
        }

        // concat_string: reverse all alpha chars → alternate UPPER/lower
        Collections.reverse(alphaChars);
        StringBuilder concat = new StringBuilder();
        for (int i = 0; i < alphaChars.size(); i++) {
            char c = alphaChars.get(i);
            concat.append(i % 2 == 0
                ? Character.toUpperCase(c)
                : Character.toLowerCase(c));
        }

        BfhlResponse res = new BfhlResponse();
        res.setSuccess(true);
        res.setUserId(Config.USER_ID);
        res.setEmail(Config.EMAIL);
        res.setRollNumber(Config.ROLL_NUMBER);
        res.setOddNumbers(oddNumbers);
        res.setEvenNumbers(evenNumbers);
        res.setAlphabets(alphabets);
        res.setSpecialCharacters(specialChars);
        res.setSum(String.valueOf(sum));
        res.setConcatString(concat.toString());

        return ResponseEntity.ok(res);
    }

    @GetMapping
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("BFHL API is live!");
    }

    private boolean isNumber(String s) {
        return s.matches("\\d+");
    }

    private boolean isAlpha(String s) {
        return s.matches("[a-zA-Z]+");
    }

    private boolean isSpecial(String s) {
        return s.matches("[^a-zA-Z0-9]+");
    }
}
