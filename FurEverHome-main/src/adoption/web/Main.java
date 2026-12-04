git commit -m "Describe your changes here"
package adoption.web;

import com.sun.net.httpserver.HttpServer;

import java.awt.Desktop;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.concurrent.Executors;

/*
 * Starts the FurEver Home website on this computer.
 * Run it from the project root (the folder that has data/ and uploads/).
 * Then open http://localhost:8080 in a browser.
 */
public class Main {

    public static void main(String[] args) throws Exception {
        Services services = new Services();
        WebApp app = new WebApp();

        new AuthPages(services, app).register();
        new AnimalPages(services).register(app);
        new AssessmentPages(services).register(app);
        new ApplicationPages(services).register(app);
        new GuidePages(services).register(app);
        new ProfilePages(services, app).register();

        int port = 8080;
        HttpServer server = null;
        for (int i = 0; i < 10 && server == null; i++) {
            try {
                // localhost only: other computers cannot open the site
                server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), port + i), 0);
                port += i;
            } catch (java.net.BindException e) {
                // port busy, try the next one
            }
        }
        if (server == null) {
            System.out.println("Could not start: ports 8080-8089 are busy.");
            return;
        }

        server.createContext("/", app);
        server.setExecutor(Executors.newFixedThreadPool(8));
        server.start();

        String url = "http://localhost:" + port;
        System.out.println("FurEver Home is running at " + url);
        System.out.println("Press Ctrl+C in this terminal to stop it.");
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(url));
            }
        } catch (Exception e) {
            // the person can open the link by hand
        }
    }
}
