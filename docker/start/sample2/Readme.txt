docker --version
docker run hello-world
docker build -t my-cpp-app .
docker run --rm my-cpp-app


--------------------------
Command	                       Purpose
docker images	            List downloaded and created images
docker ps	                Show running containers
docker ps -a	            Show all containers
docker run IMAGE	        Run an image
docker stop CONTAINER	    Stop a running container
docker rm CONTAINER	        Remove a container
docker rmi IMAGE	        Remove an image
docker logs CONTAINER   	View container logs