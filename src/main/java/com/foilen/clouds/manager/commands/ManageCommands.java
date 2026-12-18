package com.foilen.clouds.manager.commands;

import com.foilen.clouds.manager.services.ManageService;
import com.foilen.smalltools.tools.AbstractBasics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.core.command.annotation.Option;
import org.springframework.stereotype.Component;

@Component
public class ManageCommands extends AbstractBasics {

    @Autowired
    private ManageService manageService;

    @Command(description = "Add/update resources that are in file")
    public void manageResources(
            @Option String file
    ) {
        manageService.manage(file);
    }

    @Command(description = "Export resources in file")
    public void manageResourcesExport(
            @Option String file
    ) {
        manageService.export(file);
    }

}
