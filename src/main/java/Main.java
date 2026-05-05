import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Server server = new Server(8);
        server.addHandler("GET",
                "/messages,",
                (request, response) -> {
                    response.send("Hello from /messages");
                });
        server.listen(8080);
    }
}

