pipeline {
    agent any

    tools {
        jdk   'JDK21'
        maven 'M3'
    }

    triggers {
        githubPush()
    }

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Unit tests') {
            steps { sh 'mvn -B clean test' }
            post {
                always {
                    junit allowEmptyResults: true, testResults: '**/target/surefire-reports/*.xml'
                }
            }
        }
        stage('Package') {
            steps { sh 'mvn -B package -DskipTests' }
            post {
                success { archiveArtifacts artifacts: 'target/*.jar', fingerprint: true }
            }
        }
    }

    post {
        success { echo 'Build OK: deliverable created in target/' }
        failure { echo 'Build failed' }
    }
}
