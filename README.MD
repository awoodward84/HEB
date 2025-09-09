To run your application, use Docker Compose to build and start all three services. 
Just open your terminal in the root directory and execute a single command. 
The --build flag is essential to ensure your code changes are included in the Docker images. 
Once the containers are running, you can access your frontend in your browser.

bash
'docker-compose up' command  or 'docker compose up --build' command for recent changes
Access the application at: http://localhost:3000

USERS:default credentials for testing purposes:

admin: admin123     
user: user123

To take down all your services and remove their containers, networks, and volumes, 
use the docker compose down command with the -v flag.

Bash
docker compose down -v