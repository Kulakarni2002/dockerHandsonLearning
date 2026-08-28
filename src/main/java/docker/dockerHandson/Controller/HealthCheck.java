import java.docker.dockerHandson.Controller;

@RestController
@SLF4j
@Path("/app/Health")
public class HealthCheck{

@GET
private void respondHello()
{
log.info("i am healthy")
}

}