
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out SecureCart source code from GitHub...'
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
                echo 'Checking Docker Engine connectivity...'
                bat '"C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" info'
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Building SecureCart Docker image...'
                bat '"C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" build -t securecart:ci .'
            }
        }

        stage('Trivy Security Scan') {
            steps {
                echo 'Scanning SecureCart for HIGH and CRITICAL vulnerabilities...'

                bat '''
                "C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" pull aquasec/trivy:latest

                "C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" save securecart:ci -o securecart-ci.tar

                "C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" run --rm -v trivy-cache:/root/.cache/ -v "%WORKSPACE%:/work" aquasec/trivy:latest --cache-dir /root/.cache/trivy --timeout 10m image --input /work/securecart-ci.tar --scanners vuln --severity HIGH,CRITICAL --exit-code 1
                '''

                echo 'Trivy scan passed!'
            }
        }

        stage('Docker Hub Push') {
            steps {
                echo 'Security scan passed. Publishing image to Docker Hub...'

                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKERHUB_USERNAME',
                    passwordVariable: 'DOCKERHUB_TOKEN'
                )]) {
                    bat '''
                    "C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" login -u "%DOCKERHUB_USERNAME%" --password-stdin < nul
                    '''
                    // Authenticate using the token through standard input.
                    bat '''
                    echo %DOCKERHUB_TOKEN% | "C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" login -u "%DOCKERHUB_USERNAME%" --password-stdin
                    "C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" tag securecart:ci shreyacn05/securecart:1.0
                    "C:\\Users\\Shreya C N\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe" push shreyacn05/securecart:1.0
                    '''
                }
            }
        }
    }

    post {
        always {
            bat 'if exist securecart-ci.tar del /q securecart-ci.tar'
        }

        success {
            echo 'SUCCESS: SecureCart CI pipeline completed and image published!'
        }

        failure {
            echo 'FAILURE: Pipeline stopped. Check the Console Output.'
        }
    }
}
