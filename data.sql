USE promptpulse;
INSERT INTO engineers (id,full_name,team,monthly_token_limit,active) VALUES
(1,'Nour Ben Salem','Platform',10000,1),(2,'Yassine Trabelsi','Data',16000,1),(3,'Meriem Jlassi','Security',8000,1);
INSERT INTO llm_models (id,provider,model_name,active) VALUES
(1,'OpenAI','ChatGPT',1),(2,'Anthropic','Claude',1),(3,'DeepSeek','DeepSeek',1);
INSERT INTO engineer_models (engineer_id,model_id) VALUES (1,1),(1,2),(2,2),(3,3),(3,2);
INSERT INTO usage_logs (engineer_id,model_id,input_tokens,output_tokens,purpose,used_at) VALUES
(1,1,4000,1000,'Code review',NOW()),(1,2,1500,500,'Documentation',NOW()),(2,2,3000,1000,'Log analysis',NOW()),
(3,3,3000,1000,'Security audit',NOW()),(3,2,3000,1000,'Incident summary',NOW());
