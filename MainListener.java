package MainPackage;

import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.entities.channel.middleman.MessageChannel;
import net.dv8tion.jda.api.entities.emoji.Emoji;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.requests.Route.Emojis;

public class MainListener extends ListenerAdapter
{
	public MainListener()
	{
		
	}
    @Override
    public void onMessageReceived(MessageReceivedEvent event)
    {
        Emoji emojiToUse = Emoji.fromUnicode("🇫🇷");        
        if(event.getAuthor().isBot())
            return;

        Message message = event.getMessage();
        String content = message.getContentRaw().toLowerCase();

        if(content.contains("france") || content.contains("baguette") || content.contains("napoleon") || content.contains("fanboy") || content.contains("french") || content.contains("spy") || content.contains("paris") || content.contains("snail") || content.contains("snails"))
        {
            MessageChannel channel = event.getChannel();
            message.addReaction(emojiToUse).queue();
        }
    }
    
    
}
