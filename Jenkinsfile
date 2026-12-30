
pipeline {
    agent any

    options {
        skipDefaultCheckout(true)
    }

    tools {
        jdk 'JDK-21'
        maven 'Maven-3.9.9'
    }

    stages {

        stage('Verify Tools') {
            steps {
                echo 'Checking Java, Maven and Docker'
                bat 'java -version'
                bat 'mvn -version'
                bat 'docker --version'
            }
        }

        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub'
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                echo 'Building application and running tests'
                bat 'mvn clean verify'
            }
        }

        stage('Build Docker Image') {
            steps {
                echo 'Building Spring Boot Docker image'
                bat 'docker build -t springboot-microservice:%BUILD_NUMBER% .'
            }
        }

        stage('Verify Docker Image') {
            steps {
                echo 'Verifying Docker image'
                bat 'docker images springboot-microservice'
            }
        }

        stage('Run AI-enabled Docker Container') {
            steps {
                echo 'Starting AI-enabled Spring Boot container'

                // Remove previous container if it exists
                bat 'docker rm -f springboot-ai-demo >NUL 2>&1 || exit /b 0'

                withCredentials([
                    string(
                        credentialsId: 'openai-api-key',
                        variable: 'OPENAI_API_KEY'
                    )
                ]) {
                    bat '''
                        docker run -d --name springboot-ai-demo -p 8080:8080 -e OPENAI_API_KEY springboot-microservice:%BUILD_NUMBER%
                    '''
                }
            }
        }

        stage('Verify Welcome Endpoint') {
            steps {
                echo 'Testing /welcome endpoint'

                bat 'powershell -NoProfile -Command "Start-Sleep -Seconds 15"'

                bat '''
                    curl.exe -f http://localhost:8080/welcome
                    if errorlevel 1 exit /b 1
                '''
            }
        }

        stage('Verify AI Endpoint') {
            steps {
                echo 'Testing Spring AI and OpenAI integration'

                bat '''
                    powershell -NoProfile -Command "$body = @{ conversationId = 'jenkins-demo'; message = 'Explain dependency injection in one sentence' } | ConvertTo-Json; $r = Invoke-RestMethod -Uri 'http://localhost:8080/ai/chat' -Method Post -ContentType 'application/json' -Body $body; if ([string]::IsNullOrWhiteSpace($r.response)) { throw 'AI response was empty' }; Write-Output 'AI endpoint returned a response successfully.'"
                '''
            }
        }
    }

    post {
        success {
            echo 'CI/CD pipeline completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Please check the console output.'
        }
    }
}
