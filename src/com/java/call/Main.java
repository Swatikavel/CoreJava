package com.java.call;

class Video {
    Video() {
        System.out.println("Class Parent");
    }
}

interface Play {
    void playing();
}

class Audio extends Video implements Play {

    String name = "Java";

    Audio() {
        System.out.println("Name of Child: " + name);
    }

    public void playing() {
        System.out.println("Check");
    }
}

public class Main {
    public static void main (String[] args){
        Audio a = new Audio();
        a.playing();
    }
}
