docker build -t my-first-docker-image . 
# -t means tag, that is your docker image name. period(.),means current directory
#you can see your built image using following Command
docker images
docker run -d --name my-first-container my-first-docker-image
"""
    Part	                         Meaning
docker run	                  Create and start a container
-d	                          Run in background (detached mode)
--name my-first-container	  Give the container a name
my-first-docker-image         Name of your Docker image

"""

docker run --rm my-cpp-app

