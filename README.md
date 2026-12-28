# ThaliFix 🍽️

Budget nutrition support system for hostel/PG students and young professionals in India.

Hostel/PG life me calories toh poori ho jati hain, lekin protein, fiber aur micronutrients chup-chaap kam reh jate hain — aur budget bhi limited hota hai. ThaliFix aapke height, weight, goal (bulking / cutting / maintaining) aur monthly budget ke hisaab se daily nutrition targets banata hai, phir Indian market ke saste options suggest karta hai jo usi budget me diet complete karein.

## Stack
- **Frontend:** React + Tailwind CSS + Framer Motion
- **Backend:** Spring Boot (REST APIs, Spring Security + JWT)
- **Database:** SQL (MySQL/PostgreSQL)
- **AI:** Gemini (free tier) — food recognition from photo/Hinglish text, label scanning, simple explanations
- **RAG:** Retrieval over the food database and a verified nutrition knowledge base — semantic food search ("gym ke baad kuch protein wala sasta"), nutrition Q&A grounded in verified sources, and mess-menu item matching

## Core design decision
AI sirf khana pehchanega, saare numbers backend calculate karega. Gemini recognises food and explains suggestions; RAG only retrieves relevant foods/knowledge. Every number (calories, protein, budget) is calculated deterministically in Spring Boot + SQL — so nutrition values never hallucinate.

## Roadmap
- [x] Day 1: Project setup + database design
- [ ] Phase 2: Indian food nutrition + price seed data, manual meal logging, dashboard
- [ ] Phase 3: Gemini photo/text meal parsing with confirmation screen
- [ ] Phase 4: Weekly deficiency radar, budget swap engine, mess-menu mode, RAG food search + nutrition Q&A
- [ ] Phase 5: Label scanner, monthly grocery list, deployment

## Build in public
Built phase by phase, with daily learning updates on LinkedIn.
