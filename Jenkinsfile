pipeline {
  agent any
  tools { jdk 'JDK21'; maven 'M3' }
  triggers { githubPush() }
  environment {
    IMAGE = "eyae2/back-demo"
  }
  stages {
    stage('Checkout') { steps { checkout scm } }
    stage('Unit tests') {
      steps { sh 'mvn -B clean test' }
      post { always { junit allowEmptyResults: true, testResults: '**/target/surefire-reports/*.xml' } }
    }
    stage('Package') {
      steps { sh 'mvn -B package -DskipTests' }
      post { success { archiveArtifacts artifacts: 'target/*.jar', fingerprint: true } }
    }
    stage('Docker Build') {
      steps { sh 'docker build -t $IMAGE:$BUILD_NUMBER -t $IMAGE:latest .' }
    }
    stage('Docker Push') {
      steps {
        withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
            usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
          sh '''
            echo $DH_PASS | docker login -u $DH_USER --password-stdin
            docker push $IMAGE:$BUILD_NUMBER
            docker push $IMAGE:latest
          '''
        }
      }
    }
  }
  post {
    always { sh 'docker logout || true' }
    success { echo 'Build OK: image pushed to DockerHub' }
    failure { echo 'Build failed' }
  }
}
