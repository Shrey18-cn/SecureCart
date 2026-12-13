
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                echo 'Source code checked out successfully'
            }
        }

        stage('Environment Check') {
            steps {
                bat 'whoami'
                bat 'git --version'
                bat 'java -version'
                bat 'mvn -version'
                bat 'docker --version'
                bat 'kubectl version --client'
            }
        }

        stage('Build and Test') {
            steps {
                bat 'mvn clean test package'
            }
        }
    }

    post {
        success {
            echo 'SecureCart pipeline completed successfully!'
        }
        failure {
            echo 'SecureCart pipeline failed. Check the console output.'
        }
    }
}
