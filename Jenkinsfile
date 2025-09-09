node{
    def IMAGE_NAME = "myapp"
    def IMAGE_TAG = "1.0"
    stage("checkout"){
        git branch: 'main',
        credentialsId: 'sas',
        url: 'https://github.com/saswat7sahu/GuessNumber.git'
    }
    stage("build"){
        sh 'mvn clean package -DskipTests'
    }
    stage("create docker image"){
        sh "docker build -t ${IMAGE_NAME}:${IMAGE_TAG} ."
    }
    stage("run container"){
        sh "docker rm -f ${IMAGE_NAME}-container || true"
        // Run new container
        sh "docker run -d -p 9001:9001 --name ${IMAGE_NAME}-container ${IMAGE_NAME}:${IMAGE_TAG}"
    }
}
