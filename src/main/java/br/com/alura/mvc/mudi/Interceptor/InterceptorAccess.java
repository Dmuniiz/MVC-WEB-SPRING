package br.com.alura.mvc.mudi.Interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class InterceptorAccess implements HandlerInterceptor {

    public static List<Timestamp> timestampList = new ArrayList<Timestamp>();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        var timestamp = new Timestamp();
        timestamp.setPath(request.getRequestURI());
        timestamp.setData(LocalDateTime.now());

        request.setAttribute("log", timestamp);

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        Timestamp log = (Timestamp) request.getAttribute("log");
        log.setDuracao(Duration.between(log.getData(), LocalDateTime.now() ));

        timestampList.add(log);
    }

    public static class Timestamp {
        private String path;
        private LocalDateTime data;
        private Duration duracao;

        public Duration getDuracao() {
            return duracao;
        }

        public void setDuracao(Duration duracao) {
            this.duracao = duracao;
        }

        public LocalDateTime getData() {
            return data;
        }

        public void setData(LocalDateTime data) {
            this.data = data;
        }

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }
    }


}
