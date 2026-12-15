
pipeline {
    agent any

    tools {
        jdk 'JDK25'
        maven 'Maven3'
    }

    environment {
        IMAGE_NAME = 'rohansharma05/dockerhub-java-app1'
        IMAGE_TAG = 'latest'
        DOCKER_PATH = 'C:\\Users\\deeks\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvn -B clean package'
            }
        }

        stage('Docker Check') {
            steps {
                bat '''
                    @echo off
                    set "PATH=%DOCKER_PATH%;%PATH%"
                    docker --version
                    docker info
                '''
            }
        }

        stage('Docker Build') {
            steps {
                bat '''
                    @echo off
                    set "PATH=%DOCKER_PATH%;%PATH%"
                    docker build -t %IMAGE_NAME%:%IMAGE_TAG% .
                '''
            }
        }

        stage('Docker Hub Login and Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_TOKEN'
                )]) {
                    powershell '''
                        $env:PATH = "$env:DOCKER_PATH;$env:PATH"

                        $env:DOCKER_TOKEN | docker login `
                            --username $env:DOCKER_USER `
                            --password-stdin

                        if ($LASTEXITCODE -ne 0) {
                            exit 1
                        }

                        docker push "$env:IMAGE_NAME`:$env:IMAGE_TAG"

                        if ($LASTEXITCODE -ne 0) {
                            exit 1
                        }

                        docker logout
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Application built and Docker image pushed successfully.'
        }

        failure {
            echo 'Pipeline failed. Check the Console Output.'
        }

        always {
            echo 'Pipeline execution finished.'
        }
    }
}
