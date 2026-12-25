def call(String Project,String ImageTag, String dockerhubuser){
  withCredentials([usernamePassword('credentialsId':"dockerhubcred",passwordVariable:"dockerhubpass",usernameVariable:"dockerhubuser")]){
    sh "docker login -u ${env.dockerhubuser} -p ${env.dockerhubpass}"
}
  sh "docker push ${dockerhubuser}/${Project}:${ImageTag}"
}
