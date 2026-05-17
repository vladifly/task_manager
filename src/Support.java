public enum Support {
    MOT1("I believe in you!"),
    MOT2("You can handle it!"),
    MOT3("You can do it!"),
    MOT4("You're a best of the best!"),
    MOT5("You'll do it quickly!"),
    MOT6("It's eazy for you!"),
    MOT7("You're capable of this!"),
    MOT8("There's just a little bit left!");

    private final String motivation;
    Support (String motivation) {this.motivation = motivation;}
    public String motivation() {return motivation;}
}
