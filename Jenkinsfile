
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Source code checked out successfully'
            }
        }

        stage('Environment Check') {
            steps {
                echo 'Checking Jenkins environment...'

                bat 'whoami'
                bat 'git --version'
                bat 'java -version'

                bat '"C:\\Users\\Shreya C N\\Downloads\\apache-maven-3.10.3-bin\\apache-maven-3.10.3\\bin\\mvn.cmd" -version'

                bat '"C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" --version'
            }
        }

        stage('Build and Test') {
            steps {
                echo 'Building SecureCart and running JUnit tests...'

                bat '"C:\\Users\\Shreya C N\\Downloads\\apache-maven-3.10.3-bin\\apache-maven-3.10.3\\bin\\mvn.cmd" clean test package'
            }
        }
stage('Docker Connectivity Check') {
    steps {
        echo 'Checking Docker Engine connectivity from Jenkins...'
        bat '"C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" context show'
        bat '"C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" info'
    }
}

stage('Docker Build') {
    steps {
        echo 'Building SecureCart Docker image...'

        bat '"C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" build -t securecart:ci .'

        echo 'Docker image built successfully!'
    }
}

    }

    post {
        success {
            echo 'SUCCESS: SecureCart build and tests completed!'
        }

        failure {
            echo 'FAILURE: Check the Console Output for details.'
        }
    }
}
