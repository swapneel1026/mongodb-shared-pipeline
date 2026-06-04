import groovy.json.JsonSlurper

def call(){
    def configText=libraryResource 'InputsConfig.json'
    def config = new JsonSlurper().parseText(configText)
    def reportURL = config.REPOSITORY_URL
    git branch:"master",
    url:reportURL
}