package com.bank.demo.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;


@Component
public class RequestResponseLoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger("http");

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {


        ContentCachingRequestWrapper req = new ContentCachingRequestWrapper(request);
        ContentCachingResponseWrapper res = new ContentCachingResponseWrapper(response);

        long start = System.currentTimeMillis();
        chain.doFilter(req, res);
        long took = System.currentTimeMillis() - start;

        String reqBody = new String(req.getContentAsByteArray(), StandardCharsets.UTF_8);
        String resBody = new String(res.getContentAsByteArray(), StandardCharsets.UTF_8);

        log.info("http_exchange method={} uri={} status={} took={}ms req_body={} res_body={}",
                req.getMethod(),
                req.getRequestURI(),
                res.getStatus(),
                took,
                reqBody,
                resBody
        );

        res.copyBodyToResponse();
    }
}
