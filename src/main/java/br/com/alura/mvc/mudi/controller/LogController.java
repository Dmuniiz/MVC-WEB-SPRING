package br.com.alura.mvc.mudi.controller;

import br.com.alura.mvc.mudi.Interceptor.InterceptorAccess;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/logs")
public class LogController {

    @GetMapping
    public List<InterceptorAccess.Timestamp> getAccess(){
        return InterceptorAccess.timestampList;
    }

}
