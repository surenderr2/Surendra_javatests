using Android.App;
using Android.Content;
using Android.Telephony;
using System.Text.RegularExpressions;

namespace SplitPulse;

// This tells Android to start this code whenever an SMS is received
[BroadcastReceiver(Enabled = true, Exported = true)]
[IntentFilter(new[] { "android.provider.Telephony.SMS_RECEIVED" }, Priority = (int)IntentFilterPriority.HighPriority)]
public class SmsReceiver : BroadcastReceiver
{
    public override void OnReceive(Context context, Intent intent)
    {
        var bundle = intent.Extras;
        if (bundle != null)
        {
            var pdus = bundle.Get("pdus") as Java.Lang.Object[];
            if (pdus != null)
            {
                foreach (var pdu in pdus)
                {
                    var sms = SmsMessage.CreateFromPdu((byte[])pdu);
                    string message = sms.DisplayMessageBody;

                    // Logic: If it's a bank SMS, grab the amount
                    if (message.Contains("debited", StringComparison.OrdinalIgnoreCase))
                    {
                        var match = Regex.Match(message, @"(?:INR|Rs|₹)\s?([\d,]+\.?\d*)");
                        if (match.Success)
                        {
                            string amount = match.Groups[1].Value;
                            Android.Widget.Toast.MakeText(context, $"SplitPulse: Detected ₹{amount}", Android.Widget.ToastLength.Long).Show();
                        }
                    }
                }
            }
        }
    }
}