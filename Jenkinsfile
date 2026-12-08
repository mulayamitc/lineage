pipeline {

    agent any

    environment {
        IMAGE_NAME = "mulayamitc/lineage-loginapp"
        IMAGE_TAG = "${BUILD_NUMBER}"
    }
    tools {
      maven 'Maven3'
    }
    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                url: 'https://github.com/mulayamitc/lineage.git'
            }
        }

        stage('Build') {
            steps {
                 bat 'mvn clean package -DskipTests'
            }
        }
      stage('Check Maven') {
        steps {
           bat 'mvn -version'
              }
          }
        stage('Docker Build') {
            steps {
                bat "docker build -t %IMAGE_NAME%:%IMAGE_TAG% ."
            }
        }

        stage('Docker Login') {
            steps {

                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-creds',
                        usernameVariable: 'DOCKER_USER',
                        passwordVariable: 'DOCKER_PASS'
                    )
                ]) {

                    bat '''
                    docker login -u %DOCKER_USER% -p %DOCKER_PASS%
                    '''
                }
            }
        }

        stage('Docker Push') {
            steps {

                bat "docker push %IMAGE_NAME%:%IMAGE_TAG%"

                bat "docker tag %IMAGE_NAME%:%IMAGE_TAG% %IMAGE_NAME%:latest"

                bat "docker push %IMAGE_NAME%:latest"
            }
        }
    }
}