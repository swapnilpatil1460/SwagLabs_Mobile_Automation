pipeline {
    agent any
    
    tools {
        maven 'Maven-3.9.0'
        jdk 'JDK-11'
    }
    
    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/swapnilpatil1460/SwagLabs_Mobile_Automation.git'
            }
        }
        
        stage('Setup Emulator') {  // Optional: Spin up Android emulator (requires Android SDK on agent)
            steps {
                script {
                    // Example: Start emulator (customize device name)
                    bat 'emulator -avd Pixel_4_API_30 -no-audio -no-window &'  // Background start
                    sleep 30  // Wait for boot
                }
            }
        }
        
        stage('Clean & Compile') {
            steps {
                bat 'mvn clean compile'
            }
        }
        
        stage('Run Mobile Tests') {
            steps {
                // Start Appium server (assumes Appium installed)
                bat 'appium &'
                sleep 5
                bat 'mvn test -Dsuite=src/test/resources/testng.xml -Dplatform=Android -DdeviceName=emulator-5554'  // Parallel via TestNG; customize capabilities
            }
        }
        
        stage('Generate & Archive Reports') {
            steps {
                junit 'target/surefire-reports/*.xml'
                
                publishHTML([
                    allowMissing: false,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'target/surefire-reports',
                    reportFiles: 'extent-report.html',
                    reportName: 'ExtentReports - SwagLabs Mobile'
                ])
            }
        }
    }
    
    post {
        always {
            // Stop Appium/Emulator
            bat 'taskkill /F /IM node.exe'  // Kills Appium (Node.js)
            bat 'adb -s emulator-5554 emu kill'  // Stops emulator
            archiveArtifacts artifacts: 'target/surefire-reports/**, reports/**', allowEmptyArchive: true
        }
        success {
            echo 'SwagLabs Mobile Pipeline Succeeded! End-to-end regression passed.'
        }
        failure {
            echo 'Mobile Tests Failed - Check Appium logs.'
            emailext subject: "Mobile Build Failed: ${env.JOB_NAME}", body: "Review emulator screenshots.", to: 'swapnilpatil1460@gmail.com'
        }
    }
}
