package com.college;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.servlet.ServletContainer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    private static final int PORT = 8080;

    public static void main(String[] args) {
        try {
            Server server = new Server(PORT);
            
            ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
            context.setContextPath("/");
            server.setHandler(context);

            ResourceConfig config = new ResourceConfig();
            config.packages("com.college.controller", "com.college.filter");
            config.register(org.glassfish.jersey.jackson.JacksonFeature.class);
            
            ServletHolder servlet = new ServletHolder(new ServletContainer(config));
            context.addServlet(servlet, "/*");

            server.start();
            logger.info("College Management System started on http://localhost:{}", PORT);
            server.join();
        } catch (Exception e) {
            logger.error("Failed to start server", e);
            System.exit(1);
        }
    }
}

