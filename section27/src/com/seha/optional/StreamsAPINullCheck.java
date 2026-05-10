package com.seha.optional;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class StreamsAPINullCheck {

    public static void main(String[] args) {
        //List<String> countriesNames1 = List.of("Canada", "France", "Germany", null, "Japan", null, "Indonesia", null, null, "Mexico");
        List<String> countriesNames1 = Arrays.asList("Canada", "France", "Germany", null, "Japan", null, "Indonesia", null, null, "Mexico");

        List<String> countriesNames2 = countriesNames1.stream()
                //.filter(object -> object != null)
                .filter(Objects::nonNull)
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(countriesNames2);

    }

}
