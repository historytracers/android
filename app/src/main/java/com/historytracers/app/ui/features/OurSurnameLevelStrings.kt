// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

// Questions, answers and explanations about the Leme family, written for children from 7 to 12 years
// old. The title and the clues of each level come from the smartphone JSON. The "surname" levels show
// how surnames changed, disappeared, came back or were moved to hide a woman.

val EnOurSurnameLevels = listOf(
    // The Surname That Moved
    SourceLevel(
        contentId = "0ce30394-7f04-478d-9366-3e8dfbea374b",
        kind = "surname",
        steps = listOf(
            SourceStep(
                question = "Who really gave the surname Leme to Pedro?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "His mother, Leonor Leme.",
                        why = "Correct! Leme was the surname of his mother's family.",
                    ),
                    SourceOption(
                        text = "His father, Braz Esteves.",
                        why = "The documents from his father's life never call him Leme.",
                    ),
                    SourceOption(
                        text = "The king.",
                        why = "Pedro's mother already had this surname. Nobody needed to give it.",
                    ),
                ),
            ),
            SourceStep(
                question = "What can happen when the surname is moved to the father?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Leonor is hidden, and we think that Leme came from a man.",
                        why = "Exactly! We must write that this surname came from a woman.",
                    ),
                    SourceOption(
                        text = "Nothing. It is only a name.",
                        why = "The name is a clue. If we move it, the clue tells a false story.",
                    ),
                    SourceOption(
                        text = "The father becomes a son of the Leme family.",
                        why = "Writing a new name on paper does not give a person other parents.",
                    ),
                ),
            ),
        ),
    ),
    // A Brother and a Sister
    SourceLevel(
        contentId = "159e5d35-9d05-4852-bba4-3f8056f9beed",
        kind = "surname",
        steps = listOf(
            SourceStep(
                question = "Where did the surname of Luzia come from?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "From her mother, Lucrécia Leme.",
                        why = "Correct! Luzia carried the surname of her mother's family.",
                    ),
                    SourceOption(
                        text = "From her father, Fernão Dias.",
                        why = "Her father's surname was Dias. Her brother Pero used it.",
                    ),
                    SourceOption(
                        text = "From her husband, Pedro Vaz de Barros.",
                        why = "His surname was Barros, and she did not use it.",
                    ),
                ),
            ),
            SourceStep(
                question = "Pero Dias and Luzia Leme had different surnames. Were they brother and sister?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Yes. They had the same parents.",
                        why = "Exactly! Relatives do not always carry the same surname.",
                    ),
                    SourceOption(
                        text = "No. Brothers and sisters always have the same surname.",
                        why = "At that time, one could use the father's surname, and another the mother's.",
                    ),
                    SourceOption(
                        text = "Only if one of them changed the surname.",
                        why = "They do not need to change anything. The parents make them brother and sister.",
                    ),
                ),
            ),
        ),
    ),
    // The Surname That Came Back
    SourceLevel(
        contentId = "1bb180cb-18b9-4700-9b90-f363914bbff4",
        kind = "surname",
        steps = listOf(
            SourceStep(
                question = "Did this family always use the surname Leme?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. It disappeared for some time, and then it came back.",
                        why = "Correct! Pero, Fernão and Garcia did not use it, and later it was used again.",
                    ),
                    SourceOption(
                        text = "Yes, because the son of Garcia said it.",
                        why = "He lived much later. Look at the names of his father and grandfather.",
                    ),
                    SourceOption(
                        text = "No. Nobody in the family used it.",
                        why = "Two women used it: Lucrécia Leme and Lucrécia Leme Borges.",
                    ),
                ),
            ),
            SourceStep(
                question = "The son of Garcia spoke only about fathers and sons. Who was hidden?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Lucrécia Leme, who brought the surname to this family.",
                        why = "Exactly! The surname came from a woman, so she must be in the story.",
                    ),
                    SourceOption(
                        text = "Garcia.",
                        why = "Garcia was his father, so he was not hidden.",
                    ),
                    SourceOption(
                        text = "Nobody.",
                        why = "Look for the first person with the surname Leme in the clues.",
                    ),
                ),
            ),
        ),
    ),
    // The Children of Maertin
    SourceLevel(
        contentId = "6ac167fc-2826-487d-9d92-14a6a7919da9",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Which clue is better?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "The letter of the king.",
                        why = "Correct! It was written when the children were alive.",
                    ),
                    SourceOption(
                        text = "The book, because it has more names.",
                        why = "A longer list is not always a better list.",
                    ),
                    SourceOption(
                        text = "Neither, because they are different.",
                        why = "Both say that the couple had children. We can still choose the better clue.",
                    ),
                ),
            ),
            SourceStep(
                question = "What do we do with Catharina, who is only in the book?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "We write \"maybe\", and we look for more clues.",
                        why = "Exactly! We do not forget her, but we are not sure yet.",
                    ),
                    SourceOption(
                        text = "We write that she was surely a daughter.",
                        why = "We need a clue from that time to be sure.",
                    ),
                    SourceOption(
                        text = "We say that somebody was lying.",
                        why = "The writer may have made a mistake. We do not know.",
                    ),
                ),
            ),
        ),
    ),
    // The Brother Who Never Was
    SourceLevel(
        contentId = "42f71710-8518-443f-a19b-e5828ffd4b87",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Was Fernão Dias a brother of Leonor Leme?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. He was the husband of her daughter.",
                        why = "Correct! He was her son-in-law. The will of Pero does not name him as a son.",
                    ),
                    SourceOption(
                        text = "Yes, because two books say it.",
                        why = "The books came much later, and the will is from the father himself.",
                    ),
                    SourceOption(
                        text = "Yes, because he was part of the family.",
                        why = "He became part of the family when he married Lucrécia.",
                    ),
                ),
            ),
            SourceStep(
                question = "Two books repeat the mistake. Does this make it true?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. The second writer only followed the first.",
                        why = "Exactly! A mistake repeated two times is still a mistake.",
                    ),
                    SourceOption(
                        text = "Yes. Two is always better than one.",
                        why = "Two clues are better only when they do not copy each other.",
                    ),
                    SourceOption(
                        text = "Yes, because books are never wrong.",
                        why = "Books can have mistakes. We must check them.",
                    ),
                ),
            ),
        ),
    ),
    // Too Young to Marry
    SourceLevel(
        contentId = "e43aafe0-94c5-46e7-afbf-ef23843cf858",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "How old was Leonor in <htdate0>?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "About 10 years old.",
                        why = "Correct! She was 2 years old, and 8 more years passed.",
                    ),
                    SourceOption(
                        text = "About 30 years old.",
                        why = "Count the years between the document and the book's date.",
                    ),
                    SourceOption(
                        text = "2 years old.",
                        why = "She was 2 when her parents were getting ready to travel. Time passed after that.",
                    ),
                ),
            ),
            SourceStep(
                question = "Is the book right about the marriage?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Probably not. She was still a child.",
                        why = "Exactly! Dates and ages help us to check a story.",
                    ),
                    SourceOption(
                        text = "Yes, because it is written in a book.",
                        why = "The dates in the documents do not fit the book.",
                    ),
                    SourceOption(
                        text = "Yes, because her child was already born.",
                        why = "Her first child was born 10 years later.",
                    ),
                ),
            ),
        ),
    ),
    // How Many Children?
    SourceLevel(
        contentId = "f6a172e0-2783-4d5a-b848-22e8d1d2bf9a",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Which clue is better?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "The will of Matheus.",
                        why = "Correct! He knew his own children.",
                    ),
                    SourceOption(
                        text = "The books, because they are newer.",
                        why = "New does not mean better. The writers never met Matheus.",
                    ),
                    SourceOption(
                        text = "None, because the numbers are different.",
                        why = "The father himself counted them. This is a very good clue.",
                    ),
                ),
            ),
            SourceStep(
                question = "Why do the books have fewer children?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Maybe they forgot the children who died young.",
                        why = "Exactly! Many people were forgotten in this way.",
                    ),
                    SourceOption(
                        text = "Because Matheus invented children.",
                        why = "He had no reason to do this.",
                    ),
                    SourceOption(
                        text = "Because Matheus could not count.",
                        why = "No clue says this. Look at what happened to some of the children.",
                    ),
                ),
            ),
        ),
    ),
    // Two Dates, One Death
    SourceLevel(
        contentId = "f97da48b-c3a4-49b4-8c63-6f41ee327751",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Which year is impossible for his death?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "<htdate1>.",
                        why = "Correct! He was still working years later.",
                    ),
                    SourceOption(
                        text = "<htdate0>.",
                        why = "This year fits: it is after his work and before the inventory.",
                    ),
                    SourceOption(
                        text = "Both are possible.",
                        why = "A person cannot work after dying!",
                    ),
                ),
            ),
            SourceStep(
                question = "What can we say for sure?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "He died after he worked in <htdate2>, and before the inventory was finished.",
                        why = "Exactly! We do not know the day, but we know the time.",
                    ),
                    SourceOption(
                        text = "He died two times.",
                        why = "A person dies only once. The writer made a mistake.",
                    ),
                    SourceOption(
                        text = "He died on the day of the inventory.",
                        why = "The inventory is made after the death, sometimes months later.",
                    ),
                ),
            ),
        ),
    ),
    // Right and Wrong in One Book
    SourceLevel(
        contentId = "7d2937c1-aa8b-4b53-b2b6-13c8a9022796",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Where did Manuel die?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "In Lisbon.",
                        why = "Correct! The inventory was made soon after his death.",
                    ),
                    SourceOption(
                        text = "In São Paulo.",
                        why = "Only the late books say this, and one repeats the other.",
                    ),
                    SourceOption(
                        text = "In both cities.",
                        why = "This is not possible! Choose the better clue.",
                    ),
                ),
            ),
            SourceStep(
                question = "The book is right about the parents, but wrong about the city. What do we do?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "We use the right part, and we correct the wrong part.",
                        why = "Exactly! We check each piece of information.",
                    ),
                    SourceOption(
                        text = "We throw the book away.",
                        why = "The book also has true information.",
                    ),
                    SourceOption(
                        text = "We believe everything in the book.",
                        why = "Being right one time does not make everything right.",
                    ),
                ),
            ),
        ),
    ),
    // Two Names for One Father
    SourceLevel(
        contentId = "6cb13eeb-a198-4eef-90de-5751ff180f84",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "What are we sure about?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "The boys were grandsons of Braz.",
                        why = "Correct! Both pages agree about this.",
                    ),
                    SourceOption(
                        text = "Their father was called Jorge.",
                        why = "The other page says Belchior. We cannot be sure about the name.",
                    ),
                    SourceOption(
                        text = "The boys had two fathers.",
                        why = "The pages speak about one father, with two different names.",
                    ),
                ),
            ),
            SourceStep(
                question = "How do we write the father in the family tree?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "As one person, and we show both names.",
                        why = "Exactly! This way, everybody can see the doubt.",
                    ),
                    SourceOption(
                        text = "As two brothers, Jorge and Belchior.",
                        why = "This would create a person who maybe never existed.",
                    ),
                    SourceOption(
                        text = "We take him out of the tree.",
                        why = "Then the boys would lose the link with their grandfather.",
                    ),
                ),
            ),
        ),
    ),
    // Salvador or Antonio?
    SourceLevel(
        contentId = "15e01ef1-031b-4f75-8adc-560ef3e2d859",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "How many children did the father have?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Four. One of them appears with two names.",
                        why = "Correct! Each list has four children.",
                    ),
                    SourceOption(
                        text = "Five, because there are five different names.",
                        why = "Each list has only four children. One boy may have two names.",
                    ),
                    SourceOption(
                        text = "Three, because three names are the same.",
                        why = "The fourth child is in both lists, with different names.",
                    ),
                ),
            ),
            SourceStep(
                question = "Can the later book help us?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Yes, it gives a good idea, but it is not proof.",
                        why = "Exactly! The idea fits both lists, and we say where it came from.",
                    ),
                    SourceOption(
                        text = "No. Later books are always wrong.",
                        why = "Later books can also have good ideas.",
                    ),
                    SourceOption(
                        text = "Yes, it proves everything.",
                        why = "The writer does not show the paper of the baptism.",
                    ),
                ),
            ),
        ),
    ),
    // The Daughters of Antonia
    SourceLevel(
        contentId = "5e8bcb02-1681-449e-9588-7803eac5d9e2",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "Which daughter are we most sure about?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Maria do Prado.",
                        why = "Correct! She is in both documents.",
                    ),
                    SourceOption(
                        text = "Maria Lemes.",
                        why = "She is only in the will.",
                    ),
                    SourceOption(
                        text = "Antonia de Castro.",
                        why = "She is only in the list. She may be a daughter too, but we have fewer clues.",
                    ),
                ),
            ),
            SourceStep(
                question = "What do we write about the husband of Maria do Prado?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Both names, because we do not know if they were the same man.",
                        why = "Exactly! Maybe he had two names, or maybe she married two times.",
                    ),
                    SourceOption(
                        text = "Only the name that we like more.",
                        why = "We cannot choose without a clue.",
                    ),
                    SourceOption(
                        text = "That she did not marry.",
                        why = "Both documents say that she had a husband.",
                    ),
                ),
            ),
        ),
    ),
    // I Was There!
    SourceLevel(
        contentId = "e23e7d9a-61fe-4f5d-8e77-d4b86fff55f5",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Which clue is better?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "The words of Aleixo.",
                        why = "Correct! He was there. We call him a witness.",
                    ),
                    SourceOption(
                        text = "The words of the writer, because they are newer.",
                        why = "The writer was not there.",
                    ),
                    SourceOption(
                        text = "Neither. A play is not important.",
                        why = "A play can also tell us where people were.",
                    ),
                ),
            ),
            SourceStep(
                question = "When could we believe the writer?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "If someone finds a document from that time about São Paulo.",
                        why = "Exactly! With a new clue, we can change our answer.",
                    ),
                    SourceOption(
                        text = "Never. We can never change our answer.",
                        why = "Good detectives change their answer when they find better clues.",
                    ),
                    SourceOption(
                        text = "Always, because writers know everything.",
                        why = "Writers need clues too.",
                    ),
                ),
            ),
        ),
    ),
    // An Old Paper in a New Book
    SourceLevel(
        contentId = "4fa0c2aa-82a3-41d6-8f05-78831eecee37",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Is the printed will still a good clue?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Yes. It keeps the words of Fernão.",
                        why = "Correct! The book is new, but the words are old.",
                    ),
                    SourceOption(
                        text = "No, because every printed book is a bad clue.",
                        why = "We must ask what the book has inside. This one has an old document.",
                    ),
                    SourceOption(
                        text = "No, because Fernão did not print it.",
                        why = "He made the will. Other people only copied it.",
                    ),
                ),
            ),
            SourceStep(
                question = "Which son married in Bahia?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Francisco.",
                        why = "Exactly! His father says it in the will.",
                    ),
                    SourceOption(
                        text = "Antonio.",
                        why = "Only the other book says this.",
                    ),
                    SourceOption(
                        text = "Both.",
                        why = "The will names only one son who married there.",
                    ),
                ),
            ),
        ),
    ),
    // Where Did They Live?
    SourceLevel(
        contentId = "0d7b4b81-0432-427c-9ab5-d49dd3d3020b",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Where did they live before going to Brazil?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "In Óbidos.",
                        why = "Correct! The document was written when they were getting ready to leave.",
                    ),
                    SourceOption(
                        text = "On the island of Madeira.",
                        why = "Only the late book says this.",
                    ),
                    SourceOption(
                        text = "In Brazil.",
                        why = "They were still in Portugal, selling their land.",
                    ),
                ),
            ),
            SourceStep(
                question = "The document and the other person agree. Why is this good?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "They are two different clues that say the same thing.",
                        why = "Exactly! Nobody copied, so we can be more sure.",
                    ),
                    SourceOption(
                        text = "Because one copied the other.",
                        why = "They were made by different people, for different reasons.",
                    ),
                    SourceOption(
                        text = "It is not important.",
                        why = "When different clues agree, we can be more sure.",
                    ),
                ),
            ),
        ),
    ),
    // An Unfair Idea
    SourceLevel(
        contentId = "1983cad5-be94-4028-b694-2246559e1ae3",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "\"Noble families are better than other families.\" Is this a fact or an idea?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "It is an idea, and it is wrong.",
                        why = "Correct! Indigenous people and noble people have the same value.",
                    ),
                    SourceOption(
                        text = "It is a fact, because many people believed it.",
                        why = "Many people can believe something that is wrong.",
                    ),
                    SourceOption(
                        text = "It is a fact, because noble families had a title.",
                        why = "A title is only a paper. It does not make one person better than another.",
                    ),
                ),
            ),
            SourceStep(
                question = "Imagine a book about this family that does not have these children. What do we do?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "We add the children, and we look for the names of their mothers.",
                        why = "Exactly! They are part of the family, like everybody else.",
                    ),
                    SourceOption(
                        text = "We leave them out, because they did not receive the things.",
                        why = "They were his children, with or without the things that he left.",
                    ),
                    SourceOption(
                        text = "We say that Braz had no children.",
                        why = "The judge spoke about his children, so we know that they existed.",
                    ),
                ),
            ),
        ),
    ),
    // A Noble Grandfather?
    SourceLevel(
        contentId = "06c06a50-421a-4470-aff4-1d17fad4bf92",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "Which clues are closer to the life of Paschoal?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "The document and the people who lived closer to his time.",
                        why = "Correct! The book came much later.",
                    ),
                    SourceOption(
                        text = "The late book.",
                        why = "Late means that it was written a long time after.",
                    ),
                    SourceOption(
                        text = "They are all the same.",
                        why = "Ask when each clue was made.",
                    ),
                ),
            ),
            SourceStep(
                question = "Why could the book change his story?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Maybe the writer wanted the family to look noble.",
                        why = "Exactly! We cannot be sure. But some people had a wrong idea: that noble ancestors were better. All ancestors have the same value.",
                    ),
                    SourceOption(
                        text = "Because Paschoal asked for it.",
                        why = "He had died long before the book.",
                    ),
                    SourceOption(
                        text = "Because nobody knew his name.",
                        why = "The documents have his name.",
                    ),
                ),
            ),
        ),
    ),
    // A Longer Surname
    SourceLevel(
        contentId = "3a3fe51a-3423-472e-9782-2b13a8f67aa4",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "Did the documents use the surname Paes Leme for these brothers?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. The longer surname is in the later books.",
                        why = "Correct! Somebody added a part to their names later.",
                    ),
                    SourceOption(
                        text = "Yes, for both brothers.",
                        why = "Read the names in the second clue again.",
                    ),
                    SourceOption(
                        text = "Yes, but only for Pero Dias.",
                        why = "The documents call him only Pero Dias.",
                    ),
                ),
            ),
            SourceStep(
                question = "The writer also had the surname Paes Leme. What do we ask?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Did he want his surname to look older?",
                        why = "Exactly! We can love our family and still tell its story in the wrong way.",
                    ),
                    SourceOption(
                        text = "Nothing. He knew everything about his family.",
                        why = "He lived long after these brothers. He needed clues too.",
                    ),
                    SourceOption(
                        text = "Can we burn his book?",
                        why = "No! The book still helps us. We only need to check it.",
                    ),
                ),
            ),
        ),
    ),
)

val PtOurSurnameLevels = listOf(
    // O sobrenome que mudou de lugar
    SourceLevel(
        contentId = "0ce30394-7f04-478d-9366-3e8dfbea374b",
        kind = "surname",
        steps = listOf(
            SourceStep(
                question = "Quem realmente deu o sobrenome Leme a Pedro?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sua mãe, Leonor Leme.",
                        why = "Correto! Leme era o sobrenome da família da mãe dele.",
                    ),
                    SourceOption(
                        text = "Seu pai, Braz Esteves.",
                        why = "Os documentos do tempo do pai nunca o chamam de Leme.",
                    ),
                    SourceOption(
                        text = "O rei.",
                        why = "A mãe de Pedro já tinha este sobrenome. Ninguém precisava dar.",
                    ),
                ),
            ),
            SourceStep(
                question = "O que pode acontecer quando o sobrenome passa para o pai?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Leonor fica escondida, e pensamos que Leme veio de um homem.",
                        why = "Exatamente! Devemos escrever que este sobrenome veio de uma mulher.",
                    ),
                    SourceOption(
                        text = "Nada. É só um nome.",
                        why = "O nome é uma pista. Se mudamos o nome de lugar, a pista conta uma história falsa.",
                    ),
                    SourceOption(
                        text = "O pai vira um filho da família Leme.",
                        why = "Escrever um nome novo no papel não dá outros pais a uma pessoa.",
                    ),
                ),
            ),
        ),
    ),
    // Um irmão e uma irmã
    SourceLevel(
        contentId = "159e5d35-9d05-4852-bba4-3f8056f9beed",
        kind = "surname",
        steps = listOf(
            SourceStep(
                question = "De onde veio o sobrenome de Luzia?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Da mãe dela, Lucrécia Leme.",
                        why = "Correto! Luzia usava o sobrenome da família da mãe.",
                    ),
                    SourceOption(
                        text = "Do pai dela, Fernão Dias.",
                        why = "O sobrenome do pai era Dias. O irmão dela, Pero, usava esse.",
                    ),
                    SourceOption(
                        text = "Do marido dela, Pedro Vaz de Barros.",
                        why = "O sobrenome dele era Barros, e ela não o usava.",
                    ),
                ),
            ),
            SourceStep(
                question = "Pero Dias e Luzia Leme tinham sobrenomes diferentes. Eles eram irmãos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sim. Eles tinham os mesmos pais.",
                        why = "Exatamente! Parentes nem sempre têm o mesmo sobrenome.",
                    ),
                    SourceOption(
                        text = "Não. Irmãos sempre têm o mesmo sobrenome.",
                        why = "Naquele tempo, um podia usar o sobrenome do pai, e outro, o da mãe.",
                    ),
                    SourceOption(
                        text = "Só se um deles mudasse de sobrenome.",
                        why = "Eles não precisam mudar nada. São irmãos porque têm os mesmos pais.",
                    ),
                ),
            ),
        ),
    ),
    // O sobrenome que voltou
    SourceLevel(
        contentId = "1bb180cb-18b9-4700-9b90-f363914bbff4",
        kind = "surname",
        steps = listOf(
            SourceStep(
                question = "Esta família sempre usou o sobrenome Leme?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. Ele sumiu por algum tempo, e depois voltou.",
                        why = "Correto! Pero, Fernão e Garcia não o usavam, e depois ele foi usado de novo.",
                    ),
                    SourceOption(
                        text = "Sim, porque o filho de Garcia disse isso.",
                        why = "Ele viveu muito depois. Olhe os nomes do pai e do avô dele.",
                    ),
                    SourceOption(
                        text = "Não. Ninguém da família usou este sobrenome.",
                        why = "Duas mulheres o usaram: Lucrécia Leme e Lucrécia Leme Borges.",
                    ),
                ),
            ),
            SourceStep(
                question = "O filho de Garcia só falou de pais e filhos homens. Quem ficou escondido?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Lucrécia Leme, que trouxe o sobrenome para esta família.",
                        why = "Exatamente! O sobrenome veio de uma mulher, então ela deve estar na história.",
                    ),
                    SourceOption(
                        text = "Garcia.",
                        why = "Garcia era o pai dele, então não ficou escondido.",
                    ),
                    SourceOption(
                        text = "Ninguém.",
                        why = "Procure nas pistas a primeira pessoa com o sobrenome Leme.",
                    ),
                ),
            ),
        ),
    ),
    // Os filhos de Maertin
    SourceLevel(
        contentId = "6ac167fc-2826-487d-9d92-14a6a7919da9",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Qual pista é melhor?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "A carta do rei.",
                        why = "Correto! Ela foi escrita quando os filhos estavam vivos.",
                    ),
                    SourceOption(
                        text = "O livro, porque tem mais nomes.",
                        why = "Uma lista maior nem sempre é uma lista melhor.",
                    ),
                    SourceOption(
                        text = "Nenhuma, porque são diferentes.",
                        why = "As duas dizem que o casal teve filhos. Ainda podemos escolher a melhor pista.",
                    ),
                ),
            ),
            SourceStep(
                question = "O que fazemos com Catharina, que só está no livro?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Escrevemos \"talvez\", e procuramos mais pistas.",
                        why = "Exatamente! Não nos esquecemos dela, mas ainda não temos certeza.",
                    ),
                    SourceOption(
                        text = "Escrevemos que ela era filha, com certeza.",
                        why = "Precisamos de uma pista daquele tempo para ter certeza.",
                    ),
                    SourceOption(
                        text = "Dizemos que alguém estava mentindo.",
                        why = "O escritor pode ter errado. Nós não sabemos.",
                    ),
                ),
            ),
        ),
    ),
    // O irmão que nunca existiu
    SourceLevel(
        contentId = "42f71710-8518-443f-a19b-e5828ffd4b87",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Fernão Dias era irmão de Leonor Leme?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. Ele era o marido da filha dela.",
                        why = "Correto! Ele era genro dela. O testamento de Pero não o cita como filho.",
                    ),
                    SourceOption(
                        text = "Sim, porque dois livros dizem isso.",
                        why = "Os livros vieram muito depois, e o testamento é do próprio pai.",
                    ),
                    SourceOption(
                        text = "Sim, porque ele fazia parte da família.",
                        why = "Ele entrou na família quando se casou com Lucrécia.",
                    ),
                ),
            ),
            SourceStep(
                question = "Dois livros repetem o erro. Isso faz dele uma verdade?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. O segundo escritor só seguiu o primeiro.",
                        why = "Exatamente! Um erro repetido duas vezes ainda é um erro.",
                    ),
                    SourceOption(
                        text = "Sim. Dois é sempre melhor do que um.",
                        why = "Duas pistas só são melhores quando uma não copia a outra.",
                    ),
                    SourceOption(
                        text = "Sim, porque os livros nunca erram.",
                        why = "Os livros podem ter erros. Devemos verificar.",
                    ),
                ),
            ),
        ),
    ),
    // Nova demais para se casar
    SourceLevel(
        contentId = "e43aafe0-94c5-46e7-afbf-ef23843cf858",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Quantos anos Leonor tinha em <htdate0>?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Cerca de 10 anos.",
                        why = "Correto! Ela tinha 2 anos, e passaram mais 8 anos.",
                    ),
                    SourceOption(
                        text = "Cerca de 30 anos.",
                        why = "Conte os anos entre o documento e a data do livro.",
                    ),
                    SourceOption(
                        text = "2 anos.",
                        why = "Ela tinha 2 anos quando os pais se preparavam para viajar. Depois disso, o tempo passou.",
                    ),
                ),
            ),
            SourceStep(
                question = "O livro está certo sobre o casamento?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Provavelmente não. Ela ainda era uma criança.",
                        why = "Exatamente! As datas e as idades nos ajudam a verificar uma história.",
                    ),
                    SourceOption(
                        text = "Sim, porque está escrito em um livro.",
                        why = "As datas dos documentos não combinam com o livro.",
                    ),
                    SourceOption(
                        text = "Sim, porque o filho dela já tinha nascido.",
                        why = "O primeiro filho dela nasceu 10 anos depois.",
                    ),
                ),
            ),
        ),
    ),
    // Quantos filhos?
    SourceLevel(
        contentId = "f6a172e0-2783-4d5a-b848-22e8d1d2bf9a",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Qual pista é melhor?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "O testamento de Matheus.",
                        why = "Correto! Ele conhecia os próprios filhos.",
                    ),
                    SourceOption(
                        text = "Os livros, porque são mais novos.",
                        why = "Novo não quer dizer melhor. Os escritores nunca conheceram Matheus.",
                    ),
                    SourceOption(
                        text = "Nenhuma, porque os números são diferentes.",
                        why = "O próprio pai contou os filhos. É uma pista muito boa.",
                    ),
                ),
            ),
            SourceStep(
                question = "Por que os livros têm menos filhos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Talvez tenham esquecido os filhos que morreram cedo.",
                        why = "Exatamente! Muitas pessoas foram esquecidas assim.",
                    ),
                    SourceOption(
                        text = "Porque Matheus inventou filhos.",
                        why = "Ele não tinha motivo para fazer isso.",
                    ),
                    SourceOption(
                        text = "Porque Matheus não sabia contar.",
                        why = "Nenhuma pista diz isso. Veja o que aconteceu com alguns dos filhos.",
                    ),
                ),
            ),
        ),
    ),
    // Duas datas, uma morte
    SourceLevel(
        contentId = "f97da48b-c3a4-49b4-8c63-6f41ee327751",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Qual ano é impossível para a morte dele?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "<htdate1>.",
                        why = "Correto! Ele ainda trabalhava anos depois.",
                    ),
                    SourceOption(
                        text = "<htdate0>.",
                        why = "Este ano combina: vem depois do trabalho dele e antes do inventário.",
                    ),
                    SourceOption(
                        text = "Os dois são possíveis.",
                        why = "Ninguém pode trabalhar depois de morrer!",
                    ),
                ),
            ),
            SourceStep(
                question = "O que podemos dizer com certeza?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Ele morreu depois de trabalhar em <htdate2>, e antes de o inventário ficar pronto.",
                        why = "Exatamente! Não sabemos o dia, mas sabemos a época.",
                    ),
                    SourceOption(
                        text = "Ele morreu duas vezes.",
                        why = "Uma pessoa só morre uma vez. O escritor errou.",
                    ),
                    SourceOption(
                        text = "Ele morreu no dia do inventário.",
                        why = "O inventário é feito depois da morte, às vezes meses depois.",
                    ),
                ),
            ),
        ),
    ),
    // Certo e errado no mesmo livro
    SourceLevel(
        contentId = "7d2937c1-aa8b-4b53-b2b6-13c8a9022796",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Onde Manuel morreu?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Em Lisboa.",
                        why = "Correto! O inventário foi feito pouco depois da morte dele.",
                    ),
                    SourceOption(
                        text = "Em São Paulo.",
                        why = "Só os livros mais novos dizem isso, e um repete o outro.",
                    ),
                    SourceOption(
                        text = "Nas duas cidades.",
                        why = "Isso não é possível! Escolha a melhor pista.",
                    ),
                ),
            ),
            SourceStep(
                question = "O livro acerta os pais, mas erra a cidade. O que fazemos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Usamos a parte certa e corrigimos a parte errada.",
                        why = "Exatamente! Verificamos cada informação.",
                    ),
                    SourceOption(
                        text = "Jogamos o livro fora.",
                        why = "O livro também tem informações verdadeiras.",
                    ),
                    SourceOption(
                        text = "Acreditamos em tudo o que está no livro.",
                        why = "Acertar uma vez não deixa tudo certo.",
                    ),
                ),
            ),
        ),
    ),
    // Dois nomes para um pai
    SourceLevel(
        contentId = "6cb13eeb-a198-4eef-90de-5751ff180f84",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "Do que temos certeza?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Os meninos eram netos de Braz.",
                        why = "Correto! As duas páginas concordam sobre isso.",
                    ),
                    SourceOption(
                        text = "O pai deles se chamava Jorge.",
                        why = "A outra página diz Belchior. Não temos certeza do nome.",
                    ),
                    SourceOption(
                        text = "Os meninos tinham dois pais.",
                        why = "As páginas falam de um só pai, com dois nomes diferentes.",
                    ),
                ),
            ),
            SourceStep(
                question = "Como escrevemos o pai na árvore da família?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Como uma só pessoa, e mostramos os dois nomes.",
                        why = "Exatamente! Assim, todos podem ver a dúvida.",
                    ),
                    SourceOption(
                        text = "Como dois irmãos, Jorge e Belchior.",
                        why = "Isso criaria uma pessoa que talvez nunca tenha existido.",
                    ),
                    SourceOption(
                        text = "Tiramos o pai da árvore.",
                        why = "Assim os meninos perderiam a ligação com o avô.",
                    ),
                ),
            ),
        ),
    ),
    // Salvador ou Antonio?
    SourceLevel(
        contentId = "15e01ef1-031b-4f75-8adc-560ef3e2d859",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "Quantos filhos o pai tinha?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Quatro. Um deles aparece com dois nomes.",
                        why = "Correto! Cada lista tem quatro filhos.",
                    ),
                    SourceOption(
                        text = "Cinco, porque há cinco nomes diferentes.",
                        why = "Cada lista tem só quatro filhos. Um menino pode ter dois nomes.",
                    ),
                    SourceOption(
                        text = "Três, porque três nomes são iguais.",
                        why = "O quarto filho está nas duas listas, com nomes diferentes.",
                    ),
                ),
            ),
            SourceStep(
                question = "O livro mais novo pode nos ajudar?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sim, ele dá uma boa ideia, mas não é uma prova.",
                        why = "Exatamente! A ideia combina com as duas listas, e dizemos de onde ela veio.",
                    ),
                    SourceOption(
                        text = "Não. Livros mais novos estão sempre errados.",
                        why = "Livros mais novos também podem ter boas ideias.",
                    ),
                    SourceOption(
                        text = "Sim, ele prova tudo.",
                        why = "O escritor não mostra o papel do batismo.",
                    ),
                ),
            ),
        ),
    ),
    // As filhas de Antonia
    SourceLevel(
        contentId = "5e8bcb02-1681-449e-9588-7803eac5d9e2",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "De qual filha temos mais certeza?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Maria do Prado.",
                        why = "Correto! Ela está nos dois documentos.",
                    ),
                    SourceOption(
                        text = "Maria Lemes.",
                        why = "Ela só está no testamento.",
                    ),
                    SourceOption(
                        text = "Antonia de Castro.",
                        why = "Ela só está na lista. Pode ser filha também, mas temos menos pistas.",
                    ),
                ),
            ),
            SourceStep(
                question = "O que escrevemos sobre o marido de Maria do Prado?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Os dois nomes, porque não sabemos se eram o mesmo homem.",
                        why = "Exatamente! Talvez ele tivesse dois nomes, ou talvez ela tenha se casado duas vezes.",
                    ),
                    SourceOption(
                        text = "Só o nome de que gostamos mais.",
                        why = "Não podemos escolher sem uma pista.",
                    ),
                    SourceOption(
                        text = "Que ela não se casou.",
                        why = "Os dois documentos dizem que ela teve um marido.",
                    ),
                ),
            ),
        ),
    ),
    // Eu estava lá!
    SourceLevel(
        contentId = "e23e7d9a-61fe-4f5d-8e77-d4b86fff55f5",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Qual pista é melhor?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "As palavras de Aleixo.",
                        why = "Correto! Ele estava lá. Nós o chamamos de testemunha.",
                    ),
                    SourceOption(
                        text = "As palavras do escritor, porque são mais novas.",
                        why = "O escritor não estava lá.",
                    ),
                    SourceOption(
                        text = "Nenhuma. Uma peça não é importante.",
                        why = "Uma peça também pode nos contar onde as pessoas estavam.",
                    ),
                ),
            ),
            SourceStep(
                question = "Quando poderíamos acreditar no escritor?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Se alguém encontrar um documento daquele tempo sobre São Paulo.",
                        why = "Exatamente! Com uma pista nova, podemos mudar a nossa resposta.",
                    ),
                    SourceOption(
                        text = "Nunca. Não podemos mudar a nossa resposta.",
                        why = "Bons detetives mudam a resposta quando encontram pistas melhores.",
                    ),
                    SourceOption(
                        text = "Sempre, porque escritores sabem tudo.",
                        why = "Escritores também precisam de pistas.",
                    ),
                ),
            ),
        ),
    ),
    // Um papel antigo em um livro novo
    SourceLevel(
        contentId = "4fa0c2aa-82a3-41d6-8f05-78831eecee37",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "O testamento impresso ainda é uma boa pista?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sim. Ele guarda as palavras de Fernão.",
                        why = "Correto! O livro é novo, mas as palavras são antigas.",
                    ),
                    SourceOption(
                        text = "Não, porque todo livro impresso é uma pista ruim.",
                        why = "Devemos perguntar o que há dentro do livro. Este tem um documento antigo.",
                    ),
                    SourceOption(
                        text = "Não, porque não foi Fernão quem o imprimiu.",
                        why = "Ele fez o testamento. Outras pessoas só o copiaram.",
                    ),
                ),
            ),
            SourceStep(
                question = "Qual filho se casou na Bahia?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Francisco.",
                        why = "Exatamente! O pai dele diz isso no testamento.",
                    ),
                    SourceOption(
                        text = "Antonio.",
                        why = "Só o outro livro diz isso.",
                    ),
                    SourceOption(
                        text = "Os dois.",
                        why = "O testamento cita só um filho que se casou lá.",
                    ),
                ),
            ),
        ),
    ),
    // Onde eles moravam?
    SourceLevel(
        contentId = "0d7b4b81-0432-427c-9ab5-d49dd3d3020b",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Onde eles moravam antes de ir para o Brasil?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Em Óbidos.",
                        why = "Correto! O documento foi escrito quando eles se preparavam para partir.",
                    ),
                    SourceOption(
                        text = "Na ilha da Madeira.",
                        why = "Só o livro mais novo diz isso.",
                    ),
                    SourceOption(
                        text = "No Brasil.",
                        why = "Eles ainda estavam em Portugal, vendendo suas terras.",
                    ),
                ),
            ),
            SourceStep(
                question = "O documento e a outra pessoa concordam. Por que isso é bom?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "São duas pistas diferentes que dizem a mesma coisa.",
                        why = "Exatamente! Ninguém copiou, então podemos ter mais certeza.",
                    ),
                    SourceOption(
                        text = "Porque um copiou o outro.",
                        why = "Foram feitos por pessoas diferentes, por motivos diferentes.",
                    ),
                    SourceOption(
                        text = "Isso não é importante.",
                        why = "Quando pistas diferentes concordam, podemos ter mais certeza.",
                    ),
                ),
            ),
        ),
    ),
    // Uma ideia injusta
    SourceLevel(
        contentId = "1983cad5-be94-4028-b694-2246559e1ae3",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "\"Famílias nobres são melhores do que outras famílias.\" Isto é um fato ou uma ideia?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "É uma ideia, e está errada.",
                        why = "Correto! Pessoas indígenas e pessoas nobres têm o mesmo valor.",
                    ),
                    SourceOption(
                        text = "É um fato, porque muitas pessoas acreditavam nisso.",
                        why = "Muitas pessoas podem acreditar em algo errado.",
                    ),
                    SourceOption(
                        text = "É um fato, porque as famílias nobres tinham um título.",
                        why = "Um título é só um papel. Ele não faz uma pessoa ser melhor do que outra.",
                    ),
                ),
            ),
            SourceStep(
                question = "Imagine um livro sobre esta família em que faltam estes filhos. O que fazemos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Acrescentamos os filhos, e procuramos os nomes das mães deles.",
                        why = "Exatamente! Eles fazem parte da família, como todos os outros.",
                    ),
                    SourceOption(
                        text = "Deixamos os filhos de fora, porque eles não receberam as coisas.",
                        why = "Eles eram filhos dele, com ou sem as coisas que ele deixou.",
                    ),
                    SourceOption(
                        text = "Dizemos que Braz não tinha filhos.",
                        why = "O juiz falou dos filhos dele, então sabemos que eles existiram.",
                    ),
                ),
            ),
        ),
    ),
    // Um avô nobre?
    SourceLevel(
        contentId = "06c06a50-421a-4470-aff4-1d17fad4bf92",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "Quais pistas estão mais perto da vida de Paschoal?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "O documento e as pessoas que viveram mais perto do tempo dele.",
                        why = "Correto! O livro veio muito depois.",
                    ),
                    SourceOption(
                        text = "O livro mais novo.",
                        why = "Ele foi escrito muito tempo depois da vida de Paschoal.",
                    ),
                    SourceOption(
                        text = "São todas iguais.",
                        why = "Pergunte quando cada pista foi feita.",
                    ),
                ),
            ),
            SourceStep(
                question = "Por que o livro poderia mudar a história dele?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Talvez o escritor quisesse que a família parecesse nobre.",
                        why = "Exatamente! Não temos certeza. Mas algumas pessoas tinham uma ideia errada: que antepassados nobres eram melhores. Todos os antepassados têm o mesmo valor.",
                    ),
                    SourceOption(
                        text = "Porque Paschoal pediu.",
                        why = "Ele tinha morrido muito antes do livro.",
                    ),
                    SourceOption(
                        text = "Porque ninguém sabia o nome dele.",
                        why = "Os documentos têm o nome dele.",
                    ),
                ),
            ),
        ),
    ),
    // Um sobrenome mais comprido
    SourceLevel(
        contentId = "3a3fe51a-3423-472e-9782-2b13a8f67aa4",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "Os documentos usavam o sobrenome Paes Leme para estes irmãos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. O sobrenome mais comprido está nos livros mais novos.",
                        why = "Correto! Alguém acrescentou uma parte aos nomes deles depois.",
                    ),
                    SourceOption(
                        text = "Sim, para os dois irmãos.",
                        why = "Leia de novo os nomes na segunda pista.",
                    ),
                    SourceOption(
                        text = "Sim, mas só para Pero Dias.",
                        why = "Os documentos o chamam só de Pero Dias.",
                    ),
                ),
            ),
            SourceStep(
                question = "O escritor também tinha o sobrenome Paes Leme. O que perguntamos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Ele queria que o seu sobrenome parecesse mais antigo?",
                        why = "Exatamente! Podemos amar a nossa família e, mesmo assim, contar a história dela de um jeito errado.",
                    ),
                    SourceOption(
                        text = "Nada. Ele sabia tudo sobre a família dele.",
                        why = "Ele viveu muito depois destes irmãos. Também precisava de pistas.",
                    ),
                    SourceOption(
                        text = "Podemos queimar o livro dele?",
                        why = "Não! O livro ainda nos ajuda. Só precisamos verificar.",
                    ),
                ),
            ),
        ),
    ),
)

val EsOurSurnameLevels = listOf(
    // El apellido que cambió de lugar
    SourceLevel(
        contentId = "0ce30394-7f04-478d-9366-3e8dfbea374b",
        kind = "surname",
        steps = listOf(
            SourceStep(
                question = "¿Quién le dio realmente el apellido Leme a Pedro?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Su madre, Leonor Leme.",
                        why = "¡Correcto! Leme era el apellido de la familia de su madre.",
                    ),
                    SourceOption(
                        text = "Su padre, Braz Esteves.",
                        why = "Los documentos de la época del padre nunca lo llaman Leme.",
                    ),
                    SourceOption(
                        text = "El rey.",
                        why = "La madre de Pedro ya tenía este apellido. Nadie necesitaba darlo.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Qué puede pasar cuando el apellido pasa al padre?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Leonor queda escondida, y pensamos que Leme vino de un hombre.",
                        why = "¡Exacto! Debemos escribir que este apellido vino de una mujer.",
                    ),
                    SourceOption(
                        text = "Nada. Es solo un nombre.",
                        why = "El nombre es una pista. Si lo cambiamos de lugar, la pista cuenta una historia falsa.",
                    ),
                    SourceOption(
                        text = "El padre se convierte en un hijo de la familia Leme.",
                        why = "Escribir un nombre nuevo en un papel no le da otros padres a una persona.",
                    ),
                ),
            ),
        ),
    ),
    // Un hermano y una hermana
    SourceLevel(
        contentId = "159e5d35-9d05-4852-bba4-3f8056f9beed",
        kind = "surname",
        steps = listOf(
            SourceStep(
                question = "¿De dónde vino el apellido de Luzia?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "De su madre, Lucrécia Leme.",
                        why = "¡Correcto! Luzia llevaba el apellido de la familia de su madre.",
                    ),
                    SourceOption(
                        text = "De su padre, Fernão Dias.",
                        why = "El apellido del padre era Dias. Su hermano Pero lo usaba.",
                    ),
                    SourceOption(
                        text = "De su marido, Pedro Vaz de Barros.",
                        why = "El apellido de él era Barros, y ella no lo usaba.",
                    ),
                ),
            ),
            SourceStep(
                question = "Pero Dias y Luzia Leme tenían apellidos diferentes. ¿Eran hermanos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sí. Tenían los mismos padres.",
                        why = "¡Exacto! Los parientes no siempre llevan el mismo apellido.",
                    ),
                    SourceOption(
                        text = "No. Los hermanos siempre tienen el mismo apellido.",
                        why = "En esa época, uno podía usar el apellido del padre, y otro, el de la madre.",
                    ),
                    SourceOption(
                        text = "Solo si uno de ellos cambiaba de apellido.",
                        why = "No necesitan cambiar nada. Son hermanos porque tienen los mismos padres.",
                    ),
                ),
            ),
        ),
    ),
    // El apellido que volvió
    SourceLevel(
        contentId = "1bb180cb-18b9-4700-9b90-f363914bbff4",
        kind = "surname",
        steps = listOf(
            SourceStep(
                question = "¿Esta familia usó siempre el apellido Leme?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Desapareció por un tiempo, y después volvió.",
                        why = "¡Correcto! Pero, Fernão y Garcia no lo usaban, y después se usó de nuevo.",
                    ),
                    SourceOption(
                        text = "Sí, porque lo dijo el hijo de Garcia.",
                        why = "Él vivió mucho después. Mira los nombres de su padre y de su abuelo.",
                    ),
                    SourceOption(
                        text = "No. Nadie de la familia lo usó.",
                        why = "Dos mujeres lo usaron: Lucrécia Leme y Lucrécia Leme Borges.",
                    ),
                ),
            ),
            SourceStep(
                question = "El hijo de Garcia solo habló de padres e hijos varones. ¿Quién quedó escondido?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Lucrécia Leme, que trajo el apellido a esta familia.",
                        why = "¡Exacto! El apellido vino de una mujer, así que ella debe estar en la historia.",
                    ),
                    SourceOption(
                        text = "Garcia.",
                        why = "Garcia era su padre, así que no quedó escondido.",
                    ),
                    SourceOption(
                        text = "Nadie.",
                        why = "Busca en las pistas a la primera persona con el apellido Leme.",
                    ),
                ),
            ),
        ),
    ),
    // Los hijos de Maertin
    SourceLevel(
        contentId = "6ac167fc-2826-487d-9d92-14a6a7919da9",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿Qué pista es mejor?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "La carta del rey.",
                        why = "¡Correcto! Se escribió cuando los hijos estaban vivos.",
                    ),
                    SourceOption(
                        text = "El libro, porque tiene más nombres.",
                        why = "Una lista más larga no siempre es una lista mejor.",
                    ),
                    SourceOption(
                        text = "Ninguna, porque son diferentes.",
                        why = "Las dos dicen que la pareja tuvo hijos. Todavía podemos elegir la mejor pista.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Qué hacemos con Catharina, que solo está en el libro?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Escribimos \"quizá\", y buscamos más pistas.",
                        why = "¡Exacto! No la olvidamos, pero todavía no estamos seguros.",
                    ),
                    SourceOption(
                        text = "Escribimos que era hija, con seguridad.",
                        why = "Necesitamos una pista de esa época para estar seguros.",
                    ),
                    SourceOption(
                        text = "Decimos que alguien mentía.",
                        why = "El escritor pudo equivocarse. No lo sabemos.",
                    ),
                ),
            ),
        ),
    ),
    // El hermano que nunca existió
    SourceLevel(
        contentId = "42f71710-8518-443f-a19b-e5828ffd4b87",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿Fernão Dias era hermano de Leonor Leme?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Era el marido de su hija.",
                        why = "¡Correcto! Era su yerno. El testamento de Pero no lo nombra como hijo.",
                    ),
                    SourceOption(
                        text = "Sí, porque lo dicen dos libros.",
                        why = "Los libros llegaron mucho después, y el testamento es del propio padre.",
                    ),
                    SourceOption(
                        text = "Sí, porque era parte de la familia.",
                        why = "Entró en la familia cuando se casó con Lucrécia.",
                    ),
                ),
            ),
            SourceStep(
                question = "Dos libros repiten el error. ¿Eso lo convierte en verdad?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. El segundo escritor solo siguió al primero.",
                        why = "¡Exacto! Un error repetido dos veces sigue siendo un error.",
                    ),
                    SourceOption(
                        text = "Sí. Dos es siempre mejor que uno.",
                        why = "Dos pistas solo son mejores cuando una no copia a la otra.",
                    ),
                    SourceOption(
                        text = "Sí, porque los libros nunca se equivocan.",
                        why = "Los libros pueden tener errores. Debemos revisarlos.",
                    ),
                ),
            ),
        ),
    ),
    // Demasiado joven para casarse
    SourceLevel(
        contentId = "e43aafe0-94c5-46e7-afbf-ef23843cf858",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿Cuántos años tenía Leonor en <htdate0>?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Unos 10 años.",
                        why = "¡Correcto! Tenía 2 años, y pasaron 8 años más.",
                    ),
                    SourceOption(
                        text = "Unos 30 años.",
                        why = "Cuenta los años entre el documento y la fecha del libro.",
                    ),
                    SourceOption(
                        text = "2 años.",
                        why = "Tenía 2 años cuando sus padres se preparaban para viajar. Después pasó el tiempo.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿El libro tiene razón sobre el matrimonio?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Probablemente no. Ella todavía era una niña.",
                        why = "¡Exacto! Las fechas y las edades nos ayudan a revisar una historia.",
                    ),
                    SourceOption(
                        text = "Sí, porque está escrito en un libro.",
                        why = "Las fechas de los documentos no encajan con el libro.",
                    ),
                    SourceOption(
                        text = "Sí, porque su hijo ya había nacido.",
                        why = "Su primer hijo nació 10 años después.",
                    ),
                ),
            ),
        ),
    ),
    // ¿Cuántos hijos?
    SourceLevel(
        contentId = "f6a172e0-2783-4d5a-b848-22e8d1d2bf9a",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿Qué pista es mejor?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "El testamento de Matheus.",
                        why = "¡Correcto! Él conocía a sus propios hijos.",
                    ),
                    SourceOption(
                        text = "Los libros, porque son más nuevos.",
                        why = "Nuevo no quiere decir mejor. Los escritores nunca conocieron a Matheus.",
                    ),
                    SourceOption(
                        text = "Ninguna, porque los números son diferentes.",
                        why = "El propio padre los contó. Es una pista muy buena.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Por qué los libros tienen menos hijos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Quizá olvidaron a los hijos que murieron jóvenes.",
                        why = "¡Exacto! Muchas personas fueron olvidadas así.",
                    ),
                    SourceOption(
                        text = "Porque Matheus inventó hijos.",
                        why = "No tenía motivos para hacerlo.",
                    ),
                    SourceOption(
                        text = "Porque Matheus no sabía contar.",
                        why = "Ninguna pista dice eso. Mira lo que pasó con algunos de los hijos.",
                    ),
                ),
            ),
        ),
    ),
    // Dos fechas, una muerte
    SourceLevel(
        contentId = "f97da48b-c3a4-49b4-8c63-6f41ee327751",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿Qué año es imposible para su muerte?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "<htdate1>.",
                        why = "¡Correcto! Todavía trabajaba años después.",
                    ),
                    SourceOption(
                        text = "<htdate0>.",
                        why = "Este año encaja: es después de su trabajo y antes del inventario.",
                    ),
                    SourceOption(
                        text = "Los dos son posibles.",
                        why = "¡Nadie puede trabajar después de morir!",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Qué podemos decir con seguridad?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Murió después de trabajar en <htdate2>, y antes de que el inventario estuviera listo.",
                        why = "¡Exacto! No sabemos el día, pero sabemos la época.",
                    ),
                    SourceOption(
                        text = "Murió dos veces.",
                        why = "Una persona solo muere una vez. El escritor se equivocó.",
                    ),
                    SourceOption(
                        text = "Murió el día del inventario.",
                        why = "El inventario se hace después de la muerte, a veces meses después.",
                    ),
                ),
            ),
        ),
    ),
    // Lo correcto y lo falso en un libro
    SourceLevel(
        contentId = "7d2937c1-aa8b-4b53-b2b6-13c8a9022796",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿Dónde murió Manuel?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "En Lisboa.",
                        why = "¡Correcto! El inventario se hizo poco después de su muerte.",
                    ),
                    SourceOption(
                        text = "En São Paulo.",
                        why = "Solo lo dicen los libros posteriores, y uno repite al otro.",
                    ),
                    SourceOption(
                        text = "En las dos ciudades.",
                        why = "¡Eso no es posible! Elige la mejor pista.",
                    ),
                ),
            ),
            SourceStep(
                question = "El libro acierta con los padres, pero se equivoca de ciudad. ¿Qué hacemos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Usamos la parte correcta y corregimos la parte equivocada.",
                        why = "¡Exacto! Revisamos cada información.",
                    ),
                    SourceOption(
                        text = "Tiramos el libro.",
                        why = "El libro también tiene información verdadera.",
                    ),
                    SourceOption(
                        text = "Creemos todo lo que dice el libro.",
                        why = "Acertar una vez no hace que todo sea correcto.",
                    ),
                ),
            ),
        ),
    ),
    // Dos nombres para un padre
    SourceLevel(
        contentId = "6cb13eeb-a198-4eef-90de-5751ff180f84",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "¿De qué estamos seguros?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Los niños eran nietos de Braz.",
                        why = "¡Correcto! Las dos páginas están de acuerdo en esto.",
                    ),
                    SourceOption(
                        text = "Su padre se llamaba Jorge.",
                        why = "La otra página dice Belchior. No estamos seguros del nombre.",
                    ),
                    SourceOption(
                        text = "Los niños tenían dos padres.",
                        why = "Las páginas hablan de un solo padre, con dos nombres diferentes.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Cómo escribimos al padre en el árbol de la familia?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Como una sola persona, y mostramos los dos nombres.",
                        why = "¡Exacto! Así todos pueden ver la duda.",
                    ),
                    SourceOption(
                        text = "Como dos hermanos, Jorge y Belchior.",
                        why = "Esto crearía a una persona que quizá nunca existió.",
                    ),
                    SourceOption(
                        text = "Lo quitamos del árbol.",
                        why = "Entonces los niños perderían la unión con su abuelo.",
                    ),
                ),
            ),
        ),
    ),
    // ¿Salvador o Antonio?
    SourceLevel(
        contentId = "15e01ef1-031b-4f75-8adc-560ef3e2d859",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "¿Cuántos hijos tenía el padre?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Cuatro. Uno de ellos aparece con dos nombres.",
                        why = "¡Correcto! Cada lista tiene cuatro hijos.",
                    ),
                    SourceOption(
                        text = "Cinco, porque hay cinco nombres diferentes.",
                        why = "Cada lista tiene solo cuatro hijos. Un niño puede tener dos nombres.",
                    ),
                    SourceOption(
                        text = "Tres, porque tres nombres son iguales.",
                        why = "El cuarto hijo está en las dos listas, con nombres diferentes.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿El libro posterior puede ayudarnos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sí, da una buena idea, pero no es una prueba.",
                        why = "¡Exacto! La idea encaja con las dos listas, y decimos de dónde vino.",
                    ),
                    SourceOption(
                        text = "No. Los libros posteriores siempre se equivocan.",
                        why = "Los libros posteriores también pueden tener buenas ideas.",
                    ),
                    SourceOption(
                        text = "Sí, lo prueba todo.",
                        why = "El escritor no muestra el papel del bautismo.",
                    ),
                ),
            ),
        ),
    ),
    // Las hijas de Antonia
    SourceLevel(
        contentId = "5e8bcb02-1681-449e-9588-7803eac5d9e2",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "¿De qué hija estamos más seguros?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Maria do Prado.",
                        why = "¡Correcto! Está en los dos documentos.",
                    ),
                    SourceOption(
                        text = "Maria Lemes.",
                        why = "Solo está en el testamento.",
                    ),
                    SourceOption(
                        text = "Antonia de Castro.",
                        why = "Solo está en la lista. También puede ser hija, pero tenemos menos pistas.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Qué escribimos sobre el marido de Maria do Prado?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Los dos nombres, porque no sabemos si eran el mismo hombre.",
                        why = "¡Exacto! Quizá él tenía dos nombres, o quizá ella se casó dos veces.",
                    ),
                    SourceOption(
                        text = "Solo el nombre que más nos gusta.",
                        why = "No podemos elegir sin una pista.",
                    ),
                    SourceOption(
                        text = "Que no se casó.",
                        why = "Los dos documentos dicen que tuvo un marido.",
                    ),
                ),
            ),
        ),
    ),
    // ¡Yo estaba allí!
    SourceLevel(
        contentId = "e23e7d9a-61fe-4f5d-8e77-d4b86fff55f5",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿Qué pista es mejor?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Las palabras de Aleixo.",
                        why = "¡Correcto! Él estaba allí. Lo llamamos testigo.",
                    ),
                    SourceOption(
                        text = "Las palabras del escritor, porque son más nuevas.",
                        why = "El escritor no estaba allí.",
                    ),
                    SourceOption(
                        text = "Ninguna. Una obra no es importante.",
                        why = "Una obra también puede contarnos dónde estaban las personas.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Cuándo podríamos creer al escritor?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Si alguien encuentra un documento de esa época sobre São Paulo.",
                        why = "¡Exacto! Con una pista nueva, podemos cambiar nuestra respuesta.",
                    ),
                    SourceOption(
                        text = "Nunca. No podemos cambiar nuestra respuesta.",
                        why = "Los buenos detectives cambian su respuesta cuando encuentran mejores pistas.",
                    ),
                    SourceOption(
                        text = "Siempre, porque los escritores lo saben todo.",
                        why = "Los escritores también necesitan pistas.",
                    ),
                ),
            ),
        ),
    ),
    // Un papel antiguo en un libro nuevo
    SourceLevel(
        contentId = "4fa0c2aa-82a3-41d6-8f05-78831eecee37",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿El testamento impreso todavía es una buena pista?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sí. Guarda las palabras de Fernão.",
                        why = "¡Correcto! El libro es nuevo, pero las palabras son antiguas.",
                    ),
                    SourceOption(
                        text = "No, porque todo libro impreso es una mala pista.",
                        why = "Debemos preguntar qué hay dentro del libro. Este tiene un documento antiguo.",
                    ),
                    SourceOption(
                        text = "No, porque Fernão no lo imprimió.",
                        why = "Él hizo el testamento. Otras personas solo lo copiaron.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Qué hijo se casó en Bahía?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Francisco.",
                        why = "¡Exacto! Su padre lo dice en el testamento.",
                    ),
                    SourceOption(
                        text = "Antonio.",
                        why = "Solo lo dice el otro libro.",
                    ),
                    SourceOption(
                        text = "Los dos.",
                        why = "El testamento nombra solo a un hijo que se casó allí.",
                    ),
                ),
            ),
        ),
    ),
    // ¿Dónde vivían?
    SourceLevel(
        contentId = "0d7b4b81-0432-427c-9ab5-d49dd3d3020b",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿Dónde vivían antes de ir a Brasil?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "En Óbidos.",
                        why = "¡Correcto! El documento se escribió cuando se preparaban para partir.",
                    ),
                    SourceOption(
                        text = "En la isla de Madeira.",
                        why = "Solo lo dice el libro posterior.",
                    ),
                    SourceOption(
                        text = "En Brasil.",
                        why = "Todavía estaban en Portugal, vendiendo sus tierras.",
                    ),
                ),
            ),
            SourceStep(
                question = "El documento y la otra persona están de acuerdo. ¿Por qué es bueno?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Son dos pistas diferentes que dicen lo mismo.",
                        why = "¡Exacto! Nadie copió, así que podemos estar más seguros.",
                    ),
                    SourceOption(
                        text = "Porque uno copió al otro.",
                        why = "Los hicieron personas diferentes, por motivos diferentes.",
                    ),
                    SourceOption(
                        text = "No es importante.",
                        why = "Cuando pistas diferentes están de acuerdo, podemos estar más seguros.",
                    ),
                ),
            ),
        ),
    ),
    // Una idea injusta
    SourceLevel(
        contentId = "1983cad5-be94-4028-b694-2246559e1ae3",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "\"Las familias nobles son mejores que otras familias.\" ¿Esto es un hecho o una idea?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Es una idea, y está equivocada.",
                        why = "¡Correcto! Las personas indígenas y las personas nobles tienen el mismo valor.",
                    ),
                    SourceOption(
                        text = "Es un hecho, porque muchas personas lo creían.",
                        why = "Muchas personas pueden creer algo equivocado.",
                    ),
                    SourceOption(
                        text = "Es un hecho, porque las familias nobles tenían un título.",
                        why = "Un título es solo un papel. No hace a una persona mejor que otra.",
                    ),
                ),
            ),
            SourceStep(
                question = "Imagina un libro sobre esta familia en el que faltan estos hijos. ¿Qué hacemos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Añadimos a los hijos, y buscamos los nombres de sus madres.",
                        why = "¡Exacto! Son parte de la familia, como todos los demás.",
                    ),
                    SourceOption(
                        text = "Los dejamos fuera, porque no recibieron las cosas.",
                        why = "Eran sus hijos, con o sin las cosas que él dejó.",
                    ),
                    SourceOption(
                        text = "Decimos que Braz no tenía hijos.",
                        why = "El juez habló de sus hijos, así que sabemos que existieron.",
                    ),
                ),
            ),
        ),
    ),
    // ¿Un abuelo noble?
    SourceLevel(
        contentId = "06c06a50-421a-4470-aff4-1d17fad4bf92",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "¿Qué pistas están más cerca de la vida de Paschoal?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "El documento y las personas que vivieron más cerca de su época.",
                        why = "¡Correcto! El libro llegó mucho después.",
                    ),
                    SourceOption(
                        text = "El libro posterior.",
                        why = "Se escribió mucho tiempo después de la vida de Paschoal.",
                    ),
                    SourceOption(
                        text = "Son todas iguales.",
                        why = "Pregunta cuándo se hizo cada pista.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Por qué el libro podría cambiar su historia?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Quizá el escritor quería que la familia pareciera noble.",
                        why = "¡Exacto! No estamos seguros. Pero algunas personas tenían una idea equivocada: que los antepasados nobles eran mejores. Todos los antepasados tienen el mismo valor.",
                    ),
                    SourceOption(
                        text = "Porque Paschoal lo pidió.",
                        why = "Había muerto mucho antes del libro.",
                    ),
                    SourceOption(
                        text = "Porque nadie sabía su nombre.",
                        why = "Los documentos tienen su nombre.",
                    ),
                ),
            ),
        ),
    ),
    // Un apellido más largo
    SourceLevel(
        contentId = "3a3fe51a-3423-472e-9782-2b13a8f67aa4",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "¿Los documentos usaban el apellido Paes Leme para estos hermanos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. El apellido más largo está en los libros posteriores.",
                        why = "¡Correcto! Alguien añadió una parte a sus nombres después.",
                    ),
                    SourceOption(
                        text = "Sí, para los dos hermanos.",
                        why = "Lee otra vez los nombres en la segunda pista.",
                    ),
                    SourceOption(
                        text = "Sí, pero solo para Pero Dias.",
                        why = "Los documentos lo llaman solo Pero Dias.",
                    ),
                ),
            ),
            SourceStep(
                question = "El escritor también tenía el apellido Paes Leme. ¿Qué preguntamos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "¿Quería que su apellido pareciera más antiguo?",
                        why = "¡Exacto! Podemos querer a nuestra familia y, aun así, contar mal su historia.",
                    ),
                    SourceOption(
                        text = "Nada. Lo sabía todo sobre su familia.",
                        why = "Vivió mucho después de estos hermanos. También necesitaba pistas.",
                    ),
                    SourceOption(
                        text = "¿Podemos quemar su libro?",
                        why = "¡No! El libro todavía nos ayuda. Solo necesitamos revisarlo.",
                    ),
                ),
            ),
        ),
    ),
)

fun ourSurnameLevelsForLanguage(language: String): List<SourceLevel> = when (language) {
    "pt-BR" -> PtOurSurnameLevels
    "es-ES" -> EsOurSurnameLevels
    else -> EnOurSurnameLevels
}
