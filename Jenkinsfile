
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

bat '"C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" build --pull --no-cache -t securecart:ci .'

        echo 'Docker image built successfully!'
    }
}

stage('Trivy Security Scan') {
    steps {
        echo 'Scanning SecureCart image for HIGH and CRITICAL vulnerabilities...'

        bat '''
        "C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" pull aquasec/trivy:latest

        "C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" save securecart:ci -o securecart-ci.tar

        "C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" run --rm -v "%WORKSPACE%:/work" aquasec/trivy:latest --timeout 15m image --input /work/securecart-ci.tar --scanners vuln --severity HIGH,CRITICAL --exit-code 1
        '''

        echo 'Trivy scan completed successfully!'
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
   always {
       bat 'if exist securecart-ci.tar del /q securecart-ci.tar'
         }
    }
}
