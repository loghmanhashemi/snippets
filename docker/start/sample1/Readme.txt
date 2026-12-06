docker build -t my-first-docker-image . 
# -t means tag, that is your docker image name. period(.),means current directory
#you can see your built image using following Command
docker images
docker run -d --name <my-first-container> <my-first-docker-image>
"""
    Part	                         Meaning
docker run	                  Create and start a container
-d	                          Run in background (detached mode)
--name my-first-container	  Give the container a name
my-first-docker-image         Name of your Docker image

"""
docker start <container-name>
docker ps -a  # all 
docker ps -al # all + latest: -a -l
sudo usermod -aG docker $USER # add current logged in user to docker group so without sudo docker commands will run
docker run -it my-first-docker:latest sleep 10
docker run -it my-first-docker:latest ls
docker run -it my-first-docker:latest pwd
docker run --rm my-cpp-app

