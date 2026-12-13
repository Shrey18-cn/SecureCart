
pipeline {
    agent any

    environment {
        MAVEN_HOME = 'C:\\Users\\Shreya C N\\Downloads\\apache-maven-3.10.3-bin\\apache-maven-3.10.3'
        PATH = "${MAVEN_HOME}\\bin;${PATH}"
    }

    stages {
        stage('Checkout') {
            steps {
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
