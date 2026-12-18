package com.foilen.clouds.manager.services;

import com.foilen.smalltools.tools.AbstractBasics;
import org.springframework.stereotype.Component;

@Component
public class ConsoleDisplayService extends AbstractBasics implements DisplayService {

    @Override
    public void display(String text) {
        System.out.println(text);
    }

}
